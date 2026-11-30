// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class scb extends FrameLayout implements View.OnClickListener {
    public final mm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public qcb a;
    public qcb b;
    public ni5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final z88 h;
    public final j63 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final mm y;

    public scb(Context context, z88 z88Var, j63 j63Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.F = new Path();
        this.H = false;
        this.h = z88Var;
        this.n = j63Var;
        this.y = new mm(z88Var, 0L, 120L, new LinearInterpolator());
        this.E = new mm(z88Var, 0L, 360L, v43.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(zbb zbbVar) {
        if (zbbVar == null || zbbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < zbbVar.T0.size(); i++) {
            if (((lic) zbbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((lic) zbbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, fw3 fw3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, fw3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, fw3 fw3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ni5 ni5Var = this.c;
        if (ni5Var != null) {
            ni5Var.f(true);
            this.c = null;
        }
        int i = 0;
        while (true) {
            int childCount = getChildCount();
            frameLayout = this.d;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt != frameLayout) {
                removeView(childAt);
                i--;
            }
            i++;
        }
        this.b = null;
        this.E.e(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.H = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    ydb ydbVar = new ydb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, fw3Var);
                    if (storyItem != null) {
                        ydbVar.c(storyItem.views, false);
                    }
                    c3f.a(ydbVar);
                    view = ydbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    g1d g1dVar = new g1d();
                    g1dVar.c = tL_mediaAreaWeather.emoji;
                    g1dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    uf6 uf6Var = new uf6(getContext(), hl.p);
                    uf6Var.setMaxWidth(hl.q.x);
                    uf6Var.setIsVideo(true);
                    uf6Var.d(wec.t0, g1dVar.c);
                    uf6Var.setText(g1dVar.a());
                    uf6Var.e(3, tL_mediaAreaWeather.color);
                    view = new rcb(getContext(), uf6Var, mediaArea);
                } else {
                    view = new qcb(getContext(), this.h, mediaArea);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = mediaArea.coordinates.w;
            }
        }
        frameLayout.bringToFront();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        RectF rectF;
        float f;
        if (view == this.d) {
            qcb qcbVar = this.b;
            float d = this.y.d((qcbVar == null || !qcbVar.s || qcbVar.x) ? false : true);
            qcb qcbVar2 = this.b;
            boolean z = qcbVar2 != null && qcbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lq7.d4, 31);
                canvas2.drawColor(xrb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof qcb) {
                        mm mmVar = ((qcb) childAt).a;
                        qcb qcbVar3 = this.b;
                        float d3 = mmVar.d(childAt == qcbVar3 && qcbVar3.s);
                        if (d3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i2 = (int) (d3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i2);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z || d2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.G;
                if (bitmap == null) {
                    bitmap = ((x88) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(xrb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    qcb qcbVar4 = this.a;
                    float S1 = hl.S1(1.0f, (qcbVar4.y ? qcbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = hl.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.G.getWidth();
                    int height = this.G.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.G, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * S1, this.a.getScaleY() * S1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.G;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.G = null;
                }
            }
            invalidate();
        } else if (view instanceof qcb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((qcb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.H) {
            return;
        }
        this.H = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof qcb) {
                qcb qcbVar = (qcb) childAt;
                qbb qbbVar = qcbVar.I;
                if (qcbVar.w) {
                    hl.r(qbbVar);
                    hl.e3(qbbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0405  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        float f;
        Object[] objArr;
        qcb qcbVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof qcb) {
            byte b = 12;
            int i2 = 3;
            byte b2 = 1;
            int i3 = 0;
            if (view instanceof ydb) {
                ydb ydbVar = (ydb) view;
                TL_stories.MediaArea mediaArea = ydbVar.b;
                t98 t98Var = ((x88) this).J;
                boolean z2 = t98Var.s1;
                s98 s98Var = t98Var.E1;
                if (!z2 && s98Var.a != null) {
                    k89 d = k89.d(mediaArea.reaction);
                    if (!d.equals(k89.d(s98Var.a.sent_reaction))) {
                        t98Var.E0(d);
                    }
                }
                ydbVar.performHapticFeedback(3);
                ydbVar.L.a.w0(false);
                fw3 fw3Var = t98Var.a1;
                Random random = fw3Var.h;
                FrameLayout frameLayout = fw3Var.H;
                ArrayList arrayList2 = fw3Var.G;
                if (arrayList2.size() <= 12) {
                    k89 d2 = k89.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = a77.U(wl.e(fw3Var.b, d2.g));
                    }
                    float measuredHeight = ydbVar.getMeasuredHeight();
                    float measuredWidth = ydbVar.getMeasuredWidth();
                    View view2 = (View) ydbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = fw3.p(str);
                    int hashCode = ydbVar.hashCode();
                    boolean z3 = ydbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = fw3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            ew3 ew3Var = (ew3) b00.g(1, arrayList);
                            ew3Var.getClass();
                            ew3Var.e = f5;
                            ew3Var.d = f4;
                            ew3Var.a = ydbVar.getTranslationX() - (ew3Var.d / 2.0f);
                            float translationY = ydbVar.getTranslationY();
                            float f6 = ew3Var.d;
                            ew3Var.b = translationY - (1.5f * f6);
                            boolean z4 = ew3Var.m;
                            float f7 = ew3Var.a;
                            if (z4) {
                                ew3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                ew3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                    } else {
                        arrayList = arrayList2;
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                    }
                    float f8 = 100.0f;
                    if (d2.g == 0 || ydbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        fw3 fw3Var2 = fw3Var;
                        if (((ew3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        fw3Var = fw3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    fw3 fw3Var3 = fw3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i4 < 4) {
                        ew3 ew3Var2 = new ew3();
                        ew3Var2.j = yl.a(ydbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!ew3Var2.i) {
                            ew3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            ew3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        ew3Var2.p = i;
                        ew3Var2.q = null;
                        ew3Var2.k = d2.g;
                        ew3Var2.m = z;
                        ew3Var2.e = f5;
                        ew3Var2.d = f12;
                        ew3Var2.a = ydbVar.getTranslationX() - (ew3Var2.d / 2.0f);
                        float translationY2 = ydbVar.getTranslationY();
                        float f13 = ew3Var2.d;
                        ew3Var2.b = translationY2 - (1.5f * f13);
                        ew3Var2.a = ((-f13) * 1.8f) + ew3Var2.a;
                        if (fw3Var3.n) {
                            ew3Var2.j.f(frameLayout);
                        }
                        arrayList.add(ew3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                hl.e3(new qbb(this, b2), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((x88) this).I.L(new cv1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    n01.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    n01.u(getContext(), "https://" + ef7.s1(wec.t0).N2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                nu8 nu8Var = new nu8(i2, b2);
                nu8Var.w = true;
                nu8Var.T0 = this.b.b;
                nu8Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                TL_stories.MediaArea mediaArea3 = this.b.b;
                if (mediaArea3 instanceof TL_stories.TL_mediaAreaVenue) {
                    TL_stories.TL_mediaAreaVenue tL_mediaAreaVenue = (TL_stories.TL_mediaAreaVenue) mediaArea3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = tL_mediaAreaVenue.venue_id;
                    tL_messageMediaVenue.venue_type = tL_mediaAreaVenue.venue_type;
                    tL_messageMediaVenue.title = tL_mediaAreaVenue.title;
                    tL_messageMediaVenue.address = tL_mediaAreaVenue.address;
                    tL_messageMediaVenue.provider = tL_mediaAreaVenue.provider;
                    tL_messageMediaVenue.geo = tL_mediaAreaVenue.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(mediaArea3 instanceof TL_stories.TL_mediaAreaGeoPoint)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    nu8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                nu8Var.V0 = false;
                nu8Var.F0(new a77(wec.t0, tL_message, false, false));
                ((x88) this).I.L(nu8Var);
                this.b = null;
                invalidate();
                return;
            }
            qcb qcbVar2 = (qcb) view;
            this.a = qcbVar2;
            this.b = qcbVar2;
            invalidate();
            ni5 ni5Var = this.c;
            if (ni5Var != null) {
                ni5Var.f(true);
                this.c = null;
            }
            ni5 ni5Var2 = new ni5(getContext(), 0);
            Paint paint = new Paint(1);
            ni5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(ni5Var2.w));
            hf0 hf0Var = new hf0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new mi5(ni5Var2, r8));
            ni5Var2.b0 = hf0Var;
            hf0Var.setCallback(ni5Var2);
            ni5Var2.p(0.0f, this.b.getTranslationX() - hl.M(8.0f));
            ni5Var2.d = 5000L;
            this.c = ni5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131744093, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) xd6.M0(2131744094, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        gn2 gn2Var = new gn2(R.drawable.photos_arrow, 0);
                        float M = hl.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = hl.M(objArr != false ? 0.0f : 1.0f);
                        gn2Var.r = M;
                        gn2Var.s = M2;
                        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        gn2 gn2Var2 = new gn2(R.drawable.attach_arrow_right, 0);
                        float M3 = hl.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = hl.M(objArr != false ? 0.0f : 1.0f);
                        gn2Var2.r = M3;
                        gn2Var2.s = M4;
                        gn2Var2.I = -1.0f;
                        gn2Var2.J = 1.0f;
                        spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 33);
                        if (hl.K1(spannableStringBuilder)) {
                        }
                        hl.H2(spannableStringBuilder, spannableString, ">");
                        ni5Var2.u(spannableStringBuilder);
                        ni5Var2.r0 = new pcb(this, ni5Var2, r8);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) hl.M(f14)) < ((float) hl.M(100.0f))) {
                        }
                        ni5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        qcbVar = this.b;
                        if (qcbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        qcb qcbVar3 = this.b;
                        if (r8 != 0) {
                        }
                        ni5Var2.setOnClickListener(new iwa(this, b));
                        ni5Var2.setPadding(hl.M(f), hl.M(f), hl.M(f), hl.M(f));
                        this.d.addView(ni5Var2, rwe.c(f14, -1));
                        ni5Var2.w();
                        b(true);
                    }
                    ni5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131744239, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), hl.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(xrb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new yf8(b2), length, spannableStringBuilder.length(), 33);
                    ni5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    gn2 gn2Var3 = new gn2(R.drawable.photos_arrow, 0);
                    float M5 = hl.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = hl.M(objArr != false ? 0.0f : 1.0f);
                    gn2Var3.r = M5;
                    gn2Var3.s = M22;
                    spannableString3.setSpan(gn2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    gn2 gn2Var22 = new gn2(R.drawable.attach_arrow_right, 0);
                    float M32 = hl.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = hl.M(objArr != false ? 0.0f : 1.0f);
                    gn2Var22.r = M32;
                    gn2Var22.s = M42;
                    gn2Var22.I = -1.0f;
                    gn2Var22.J = 1.0f;
                    spannableString22.setSpan(gn2Var22, 0, spannableString22.length(), 33);
                    if (hl.K1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    hl.H2(spannableStringBuilder, spannableString3, ">");
                    ni5Var2.u(spannableStringBuilder);
                    ni5Var2.r0 = new pcb(this, ni5Var2, r8);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) hl.M(f142)) < ((float) hl.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ni5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    qcbVar = this.b;
                    if ((qcbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (qcbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - hl.M(f142) >= hl.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + qcbVar.getTranslationY() <= getMeasuredHeight() - hl.M(120.0f))) {
                        qcb qcbVar32 = this.b;
                        if (r8 != 0) {
                            ni5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + qcbVar32.getTranslationY());
                        } else {
                            ni5Var2.setTranslationY((qcbVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - hl.M(f142));
                        }
                    } else {
                        ni5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ni5Var2.setOnClickListener(new iwa(this, b));
                    ni5Var2.setPadding(hl.M(f), hl.M(f), hl.M(f), hl.M(f));
                    this.d.addView(ni5Var2, rwe.c(f142, -1));
                    ni5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) xd6.M0(2131744095, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            gn2 gn2Var32 = new gn2(R.drawable.photos_arrow, 0);
            float M52 = hl.M(objArr != false ? 1.0f : 2.0f);
            float M222 = hl.M(objArr != false ? 0.0f : 1.0f);
            gn2Var32.r = M52;
            gn2Var32.s = M222;
            spannableString32.setSpan(gn2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            gn2 gn2Var222 = new gn2(R.drawable.attach_arrow_right, 0);
            float M322 = hl.M(objArr != false ? -1.0f : -2.0f);
            float M422 = hl.M(objArr != false ? 0.0f : 1.0f);
            gn2Var222.r = M322;
            gn2Var222.s = M422;
            gn2Var222.I = -1.0f;
            gn2Var222.J = 1.0f;
            spannableString222.setSpan(gn2Var222, 0, spannableString222.length(), 33);
            if (hl.K1(spannableStringBuilder)) {
            }
            hl.H2(spannableStringBuilder, spannableString32, ">");
            ni5Var2.u(spannableStringBuilder);
            ni5Var2.r0 = new pcb(this, ni5Var2, r8);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) hl.M(f1422)) < ((float) hl.M(100.0f))) {
            }
            ni5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            qcbVar = this.b;
            if (qcbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            qcb qcbVar322 = this.b;
            if (r8 != 0) {
            }
            ni5Var2.setOnClickListener(new iwa(this, b));
            ni5Var2.setPadding(hl.M(f), hl.M(f), hl.M(f), hl.M(f));
            this.d.addView(ni5Var2, rwe.c(f1422, -1));
            ni5Var2.w();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof qcb) {
                qcb qcbVar = (qcb) childAt;
                TL_stories.MediaArea mediaArea = qcbVar.b;
                int measuredWidth = qcbVar.getMeasuredWidth();
                int measuredHeight = qcbVar.getMeasuredHeight();
                qcbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                qcbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                qcbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                qcbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof rcb) {
                rcb rcbVar = (rcb) childAt;
                TL_stories.MediaArea mediaArea2 = rcbVar.a;
                int measuredWidth2 = rcbVar.getMeasuredWidth();
                int measuredHeight2 = rcbVar.getMeasuredHeight();
                rcbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                rcbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                rcbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                rcbVar.setRotation((float) mediaArea2.coordinates.rotation);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof qcb) {
                qcb qcbVar = (qcb) getChildAt(i3);
                qcbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qcbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qcbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof rcb) {
                rcb rcbVar = (rcb) getChildAt(i3);
                rcbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rcbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rcbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ni5 ni5Var;
        if (getChildCount() == 0 || (ni5Var = this.c) == null || !ni5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ni5 ni5Var2 = this.c;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
