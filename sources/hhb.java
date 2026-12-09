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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class hhb extends FrameLayout implements View.OnClickListener {
    public final gn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public fhb a;
    public fhb b;
    public yl5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final od8 h;
    public final g83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final gn y;

    public hhb(Context context, od8 od8Var, g83 g83Var) {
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
        this.h = od8Var;
        this.n = g83Var;
        this.y = new gn(od8Var, 0L, 120L, new LinearInterpolator());
        this.E = new gn(od8Var, 0L, 360L, t63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(pgb pgbVar) {
        if (pgbVar == null || pgbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < pgbVar.T0.size(); i++) {
            if (((enc) pgbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((enc) pgbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, hy3 hy3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, hy3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, hy3 hy3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        yl5 yl5Var = this.c;
        if (yl5Var != null) {
            yl5Var.f(true);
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
                    oib oibVar = new oib(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, hy3Var);
                    if (storyItem != null) {
                        oibVar.c(storyItem.views, false);
                    }
                    w7f.a(oibVar);
                    view = oibVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    a6d a6dVar = new a6d();
                    a6dVar.c = tL_mediaAreaWeather.emoji;
                    a6dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    hj6 hj6Var = new hj6(getContext(), bm.p);
                    hj6Var.setMaxWidth(bm.q.x);
                    hj6Var.setIsVideo(true);
                    hj6Var.d(njc.t0, a6dVar.c);
                    hj6Var.setText(a6dVar.a());
                    hj6Var.e(3, tL_mediaAreaWeather.color);
                    view = new ghb(getContext(), hj6Var, mediaArea);
                } else {
                    view = new fhb(getContext(), this.h, mediaArea);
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
            fhb fhbVar = this.b;
            float d = this.y.d((fhbVar == null || !fhbVar.s || fhbVar.x) ? false : true);
            fhb fhbVar2 = this.b;
            boolean z = fhbVar2 != null && fhbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dv7.d4, 31);
                canvas2.drawColor(nwb.r1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof fhb) {
                        gn gnVar = ((fhb) childAt).a;
                        fhb fhbVar3 = this.b;
                        float d3 = gnVar.d(childAt == fhbVar3 && fhbVar3.s);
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
                    bitmap = ((md8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(nwb.r1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    fhb fhbVar4 = this.a;
                    float U1 = bm.U1(1.0f, (fhbVar4.y ? fhbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = bm.P;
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
                    canvas2.scale(this.a.getScaleX() * U1, this.a.getScaleY() * U1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof fhb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((fhb) view).a(canvas);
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
            if (childAt instanceof fhb) {
                fhb fhbVar = (fhb) childAt;
                n7b n7bVar = fhbVar.I;
                if (fhbVar.w) {
                    bm.r(n7bVar);
                    bm.g3(n7bVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        fhb fhbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof fhb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof oib) {
                oib oibVar = (oib) view;
                TL_stories.MediaArea mediaArea = oibVar.b;
                ie8 ie8Var = ((md8) this).J;
                boolean z3 = ie8Var.c1;
                he8 he8Var = ie8Var.o1;
                if (!z3 && he8Var.a != null) {
                    bd9 d = bd9.d(mediaArea.reaction);
                    if (!d.equals(bd9.d(he8Var.a.sent_reaction))) {
                        ie8Var.y0(d);
                    }
                }
                oibVar.performHapticFeedback(3);
                oibVar.L.a.w0(false);
                hy3 hy3Var = ie8Var.K0;
                Random random = hy3Var.h;
                FrameLayout frameLayout = hy3Var.H;
                ArrayList arrayList2 = hy3Var.G;
                if (arrayList2.size() <= 12) {
                    bd9 d2 = bd9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = pa7.U(qm.e(hy3Var.b, d2.g));
                    }
                    float measuredHeight = oibVar.getMeasuredHeight();
                    float measuredWidth = oibVar.getMeasuredWidth();
                    View view2 = (View) oibVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = hy3.p(str);
                    int hashCode = oibVar.hashCode();
                    boolean z4 = oibVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = hy3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            gy3 gy3Var = (gy3) k10.g(1, arrayList2);
                            gy3Var.getClass();
                            gy3Var.e = f4;
                            gy3Var.d = f3;
                            gy3Var.a = oibVar.getTranslationX() - (gy3Var.d / 2.0f);
                            float translationY = oibVar.getTranslationY();
                            float f6 = gy3Var.d;
                            gy3Var.b = translationY - (1.5f * f6);
                            boolean z5 = gy3Var.m;
                            float f7 = gy3Var.a;
                            if (z5) {
                                gy3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                gy3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        i = hashCode;
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                    }
                    if (d2.g == 0 || oibVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        hy3 hy3Var2 = hy3Var;
                        float f8 = f5;
                        if (((gy3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        hy3Var = hy3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    hy3 hy3Var3 = hy3Var;
                    if (i4 < 4) {
                        gy3 gy3Var2 = new gy3();
                        gy3Var2.j = sm.a(oibVar.getAnimatedEmojiDrawable(), true, true);
                        if (!gy3Var2.i) {
                            gy3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            gy3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        gy3Var2.p = i;
                        gy3Var2.q = null;
                        gy3Var2.k = d2.g;
                        gy3Var2.m = z2;
                        gy3Var2.e = f4;
                        gy3Var2.d = f3;
                        gy3Var2.a = oibVar.getTranslationX() - (gy3Var2.d / f9);
                        float translationY2 = oibVar.getTranslationY();
                        float f10 = gy3Var2.d;
                        gy3Var2.b = translationY2 - (1.5f * f10);
                        gy3Var2.a = ((-f10) * 1.8f) + gy3Var2.a;
                        if (hy3Var3.n) {
                            gy3Var2.j.f(frameLayout);
                        }
                        arrayList.add(gy3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                bm.g3(new n7b((Object) this, (byte) 15), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((md8) this).I.L(new kw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    v11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    v11.u(getContext(), "https://" + xi7.s1(njc.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                ez8 ez8Var = new ez8(i2, (byte) 1);
                ez8Var.w = true;
                ez8Var.T0 = this.b.b;
                ez8Var.setResourceProvider(this.n);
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
                    ez8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                ez8Var.V0 = false;
                ez8Var.G0(new pa7(njc.t0, tL_message, false, false));
                ((md8) this).I.L(ez8Var);
                this.b = null;
                invalidate();
                return;
            }
            fhb fhbVar2 = (fhb) view;
            this.a = fhbVar2;
            this.b = fhbVar2;
            invalidate();
            yl5 yl5Var = this.c;
            if (yl5Var != null) {
                yl5Var.f(true);
                this.c = null;
            }
            yl5 yl5Var2 = new yl5(getContext(), 0);
            Paint paint = new Paint(1);
            yl5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(yl5Var2.w));
            pg0 pg0Var = new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new xl5(yl5Var2, r7));
            yl5Var2.b0 = pg0Var;
            pg0Var.setCallback(yl5Var2);
            yl5Var2.p(0.0f, this.b.getTranslationX() - bm.M(8.0f));
            yl5Var2.d = 5000L;
            this.c = yl5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131744034, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131744036, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    yl5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131744180, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), bm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(nwb.r1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new pk8((byte) 1), length, spannableStringBuilder.length(), 33);
                    yl5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    wo2 wo2Var = new wo2(R.drawable.photos_arrow, 0);
                    float M = bm.M(!z ? 1.0f : 2.0f);
                    float M2 = bm.M(!z ? 0.0f : 1.0f);
                    wo2Var.r = M;
                    wo2Var.s = M2;
                    spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    wo2 wo2Var2 = new wo2(R.drawable.attach_arrow_right, 0);
                    float M3 = bm.M(!z ? -1.0f : -2.0f);
                    float M4 = bm.M(z ? 0.0f : 1.0f);
                    wo2Var2.r = M3;
                    wo2Var2.s = M4;
                    wo2Var2.I = -1.0f;
                    wo2Var2.J = 1.0f;
                    spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 33);
                    if (bm.M1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    bm.J2(spannableStringBuilder, spannableString, ">");
                    yl5Var2.u(spannableStringBuilder);
                    yl5Var2.r0 = new xdb(this, yl5Var2, (byte) 22);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) bm.M(f11)) < ((float) bm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    yl5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    fhbVar = this.b;
                    if ((fhbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (fhbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11) >= bm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + fhbVar.getTranslationY() <= getMeasuredHeight() - bm.M(120.0f))) {
                        fhb fhbVar3 = this.b;
                        if (r7 == 0) {
                            yl5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + fhbVar3.getTranslationY());
                        } else {
                            yl5Var2.setTranslationY((fhbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11));
                        }
                    } else {
                        yl5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    yl5Var2.setOnClickListener(new lra(this, (byte) 16));
                    yl5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    this.d.addView(yl5Var2, k1f.c(f11, -1));
                    yl5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) kh6.M0(2131744035, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            wo2 wo2Var3 = new wo2(R.drawable.photos_arrow, 0);
            float M5 = bm.M(!z ? 1.0f : 2.0f);
            float M22 = bm.M(!z ? 0.0f : 1.0f);
            wo2Var3.r = M5;
            wo2Var3.s = M22;
            spannableString3.setSpan(wo2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            wo2 wo2Var22 = new wo2(R.drawable.attach_arrow_right, 0);
            float M32 = bm.M(!z ? -1.0f : -2.0f);
            float M42 = bm.M(z ? 0.0f : 1.0f);
            wo2Var22.r = M32;
            wo2Var22.s = M42;
            wo2Var22.I = -1.0f;
            wo2Var22.J = 1.0f;
            spannableString22.setSpan(wo2Var22, 0, spannableString22.length(), 33);
            if (bm.M1(spannableStringBuilder)) {
            }
            bm.J2(spannableStringBuilder, spannableString3, ">");
            yl5Var2.u(spannableStringBuilder);
            yl5Var2.r0 = new xdb(this, yl5Var2, (byte) 22);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) bm.M(f112)) < ((float) bm.M(100.0f))) {
            }
            yl5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            fhbVar = this.b;
            if (fhbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            fhb fhbVar32 = this.b;
            if (r7 == 0) {
            }
            yl5Var2.setOnClickListener(new lra(this, (byte) 16));
            yl5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            this.d.addView(yl5Var2, k1f.c(f112, -1));
            yl5Var2.w();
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
            } else if (childAt instanceof fhb) {
                fhb fhbVar = (fhb) childAt;
                TL_stories.MediaArea mediaArea = fhbVar.b;
                int measuredWidth = fhbVar.getMeasuredWidth();
                int measuredHeight = fhbVar.getMeasuredHeight();
                fhbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                fhbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                fhbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                fhbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof ghb) {
                ghb ghbVar = (ghb) childAt;
                TL_stories.MediaArea mediaArea2 = ghbVar.a;
                int measuredWidth2 = ghbVar.getMeasuredWidth();
                int measuredHeight2 = ghbVar.getMeasuredHeight();
                ghbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                ghbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                ghbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                ghbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof fhb) {
                fhb fhbVar = (fhb) getChildAt(i3);
                fhbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((fhbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((fhbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof ghb) {
                ghb ghbVar = (ghb) getChildAt(i3);
                ghbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ghbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ghbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yl5 yl5Var;
        if (getChildCount() == 0 || (yl5Var = this.c) == null || !yl5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            yl5 yl5Var2 = this.c;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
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
