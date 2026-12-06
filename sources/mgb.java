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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class mgb extends FrameLayout implements View.OnClickListener {
    public final zm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public kgb a;
    public kgb b;
    public uk5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final kc8 h;
    public final b83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final zm y;

    public mgb(Context context, kc8 kc8Var, b83 b83Var) {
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
        this.h = kc8Var;
        this.n = b83Var;
        this.y = new zm(kc8Var, 0L, 120L, new LinearInterpolator());
        this.E = new zm(kc8Var, 0L, 360L, n63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(ufb ufbVar) {
        if (ufbVar == null || ufbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ufbVar.T0.size(); i++) {
            if (((jmc) ufbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((jmc) ufbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, cy3 cy3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, cy3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, cy3 cy3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        uk5 uk5Var = this.c;
        if (uk5Var != null) {
            uk5Var.f(true);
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
                    shb shbVar = new shb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, cy3Var);
                    if (storyItem != null) {
                        shbVar.c(storyItem.views, false);
                    }
                    b7f.a(shbVar);
                    view = shbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    f5d f5dVar = new f5d();
                    f5dVar.c = tL_mediaAreaWeather.emoji;
                    f5dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    ci6 ci6Var = new ci6(getContext(), ul.p);
                    ci6Var.setMaxWidth(ul.q.x);
                    ci6Var.setIsVideo(true);
                    ci6Var.d(uic.t0, f5dVar.c);
                    ci6Var.setText(f5dVar.a());
                    ci6Var.e(3, tL_mediaAreaWeather.color);
                    view = new lgb(getContext(), ci6Var, mediaArea);
                } else {
                    view = new kgb(getContext(), this.h, mediaArea);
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
            kgb kgbVar = this.b;
            float d = this.y.d((kgbVar == null || !kgbVar.s || kgbVar.x) ? false : true);
            kgb kgbVar2 = this.b;
            boolean z = kgbVar2 != null && kgbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yt7.d4, 31);
                canvas2.drawColor(svb.r1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof kgb) {
                        zm zmVar = ((kgb) childAt).a;
                        kgb kgbVar3 = this.b;
                        float d3 = zmVar.d(childAt == kgbVar3 && kgbVar3.s);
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
                    bitmap = ((hc8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(svb.r1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    kgb kgbVar4 = this.a;
                    float T1 = ul.T1(1.0f, (kgbVar4.y ? kgbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = ul.P;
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
                    canvas2.scale(this.a.getScaleX() * T1, this.a.getScaleY() * T1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof kgb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((kgb) view).a(canvas);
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
            if (childAt instanceof kgb) {
                kgb kgbVar = (kgb) childAt;
                rcb rcbVar = kgbVar.I;
                if (kgbVar.w) {
                    ul.r(rcbVar);
                    ul.f3(rcbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0407  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        float f;
        Object[] objArr;
        kgb kgbVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof kgb) {
            byte b = 12;
            int i2 = 3;
            byte b2 = 1;
            int i3 = 0;
            if (view instanceof shb) {
                shb shbVar = (shb) view;
                TL_stories.MediaArea mediaArea = shbVar.b;
                dd8 dd8Var = ((hc8) this).J;
                boolean z2 = dd8Var.c1;
                cd8 cd8Var = dd8Var.o1;
                if (!z2 && cd8Var.a != null) {
                    wb9 d = wb9.d(mediaArea.reaction);
                    if (!d.equals(wb9.d(cd8Var.a.sent_reaction))) {
                        dd8Var.y0(d);
                    }
                }
                shbVar.performHapticFeedback(3);
                shbVar.L.a.w0(false);
                cy3 cy3Var = dd8Var.K0;
                Random random = cy3Var.h;
                FrameLayout frameLayout = cy3Var.H;
                ArrayList arrayList2 = cy3Var.G;
                if (arrayList2.size() <= 12) {
                    wb9 d2 = wb9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = k97.U(jm.e(cy3Var.b, d2.g));
                    }
                    float measuredHeight = shbVar.getMeasuredHeight();
                    float measuredWidth = shbVar.getMeasuredWidth();
                    View view2 = (View) shbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = cy3.p(str);
                    int hashCode = shbVar.hashCode();
                    boolean z3 = shbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = cy3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            by3 by3Var = (by3) f10.g(1, arrayList);
                            by3Var.getClass();
                            by3Var.e = f5;
                            by3Var.d = f4;
                            by3Var.a = shbVar.getTranslationX() - (by3Var.d / 2.0f);
                            float translationY = shbVar.getTranslationY();
                            float f6 = by3Var.d;
                            by3Var.b = translationY - (1.5f * f6);
                            boolean z4 = by3Var.m;
                            float f7 = by3Var.a;
                            if (z4) {
                                by3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                by3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || shbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        cy3 cy3Var2 = cy3Var;
                        if (((by3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        cy3Var = cy3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    cy3 cy3Var3 = cy3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i4 < 4) {
                        by3 by3Var2 = new by3();
                        by3Var2.j = lm.a(shbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!by3Var2.i) {
                            by3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            by3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        by3Var2.p = i;
                        by3Var2.q = null;
                        by3Var2.k = d2.g;
                        by3Var2.m = z;
                        by3Var2.e = f5;
                        by3Var2.d = f12;
                        by3Var2.a = shbVar.getTranslationX() - (by3Var2.d / 2.0f);
                        float translationY2 = shbVar.getTranslationY();
                        float f13 = by3Var2.d;
                        by3Var2.b = translationY2 - (1.5f * f13);
                        by3Var2.a = ((-f13) * 1.8f) + by3Var2.a;
                        if (cy3Var3.n) {
                            by3Var2.j.f(frameLayout);
                        }
                        arrayList.add(by3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                ul.f3(new rcb(this, (byte) 9), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((hc8) this).I.L(new gw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    q11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    q11.u(getContext(), "https://" + qh7.s1(uic.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                yx8 yx8Var = new yx8(i2, b2);
                yx8Var.w = true;
                yx8Var.T0 = this.b.b;
                yx8Var.setResourceProvider(this.n);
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
                    yx8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                yx8Var.V0 = false;
                yx8Var.G0(new k97(uic.t0, tL_message, false, false));
                ((hc8) this).I.L(yx8Var);
                this.b = null;
                invalidate();
                return;
            }
            kgb kgbVar2 = (kgb) view;
            this.a = kgbVar2;
            this.b = kgbVar2;
            invalidate();
            uk5 uk5Var = this.c;
            if (uk5Var != null) {
                uk5Var.f(true);
                this.c = null;
            }
            uk5 uk5Var2 = new uk5(getContext(), 0);
            Paint paint = new Paint(1);
            uk5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(uk5Var2.w));
            kg0 kg0Var = new kg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new tk5(uk5Var2, r8));
            uk5Var2.b0 = kg0Var;
            kg0Var.setCallback(uk5Var2);
            uk5Var2.p(0.0f, this.b.getTranslationX() - ul.M(8.0f));
            uk5Var2.d = 5000L;
            this.c = uk5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131744043, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) fg6.M0(2131744044, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        ro2 ro2Var = new ro2(R.drawable.photos_arrow, 0);
                        float M = ul.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = ul.M(objArr != false ? 0.0f : 1.0f);
                        ro2Var.r = M;
                        ro2Var.s = M2;
                        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        ro2 ro2Var2 = new ro2(R.drawable.attach_arrow_right, 0);
                        float M3 = ul.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = ul.M(objArr != false ? 0.0f : 1.0f);
                        ro2Var2.r = M3;
                        ro2Var2.s = M4;
                        ro2Var2.I = -1.0f;
                        ro2Var2.J = 1.0f;
                        spannableString2.setSpan(ro2Var2, 0, spannableString2.length(), 33);
                        if (ul.L1(spannableStringBuilder)) {
                        }
                        ul.I2(spannableStringBuilder, spannableString, ">");
                        uk5Var2.u(spannableStringBuilder);
                        uk5Var2.r0 = new geb(this, uk5Var2, b);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) ul.M(f14)) < ((float) ul.M(100.0f))) {
                        }
                        uk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        kgbVar = this.b;
                        if (kgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        kgb kgbVar3 = this.b;
                        if (r8 != 0) {
                        }
                        uk5Var2.setOnClickListener(new mya(this, (byte) 13));
                        uk5Var2.setPadding(ul.M(f), ul.M(f), ul.M(f), ul.M(f));
                        this.d.addView(uk5Var2, n0f.c(f14, -1));
                        uk5Var2.w();
                        b(true);
                    }
                    uk5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131744189, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), ul.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(svb.r1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ij8(b2), length, spannableStringBuilder.length(), 33);
                    uk5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    ro2 ro2Var3 = new ro2(R.drawable.photos_arrow, 0);
                    float M5 = ul.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = ul.M(objArr != false ? 0.0f : 1.0f);
                    ro2Var3.r = M5;
                    ro2Var3.s = M22;
                    spannableString3.setSpan(ro2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    ro2 ro2Var22 = new ro2(R.drawable.attach_arrow_right, 0);
                    float M32 = ul.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = ul.M(objArr != false ? 0.0f : 1.0f);
                    ro2Var22.r = M32;
                    ro2Var22.s = M42;
                    ro2Var22.I = -1.0f;
                    ro2Var22.J = 1.0f;
                    spannableString22.setSpan(ro2Var22, 0, spannableString22.length(), 33);
                    if (ul.L1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    ul.I2(spannableStringBuilder, spannableString3, ">");
                    uk5Var2.u(spannableStringBuilder);
                    uk5Var2.r0 = new geb(this, uk5Var2, b);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) ul.M(f142)) < ((float) ul.M(100.0f)) ? (byte) 1 : (byte) 0;
                    uk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    kgbVar = this.b;
                    if ((kgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (kgbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - ul.M(f142) >= ul.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + kgbVar.getTranslationY() <= getMeasuredHeight() - ul.M(120.0f))) {
                        kgb kgbVar32 = this.b;
                        if (r8 != 0) {
                            uk5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + kgbVar32.getTranslationY());
                        } else {
                            uk5Var2.setTranslationY((kgbVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - ul.M(f142));
                        }
                    } else {
                        uk5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    uk5Var2.setOnClickListener(new mya(this, (byte) 13));
                    uk5Var2.setPadding(ul.M(f), ul.M(f), ul.M(f), ul.M(f));
                    this.d.addView(uk5Var2, n0f.c(f142, -1));
                    uk5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) fg6.M0(2131744045, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            ro2 ro2Var32 = new ro2(R.drawable.photos_arrow, 0);
            float M52 = ul.M(objArr != false ? 1.0f : 2.0f);
            float M222 = ul.M(objArr != false ? 0.0f : 1.0f);
            ro2Var32.r = M52;
            ro2Var32.s = M222;
            spannableString32.setSpan(ro2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            ro2 ro2Var222 = new ro2(R.drawable.attach_arrow_right, 0);
            float M322 = ul.M(objArr != false ? -1.0f : -2.0f);
            float M422 = ul.M(objArr != false ? 0.0f : 1.0f);
            ro2Var222.r = M322;
            ro2Var222.s = M422;
            ro2Var222.I = -1.0f;
            ro2Var222.J = 1.0f;
            spannableString222.setSpan(ro2Var222, 0, spannableString222.length(), 33);
            if (ul.L1(spannableStringBuilder)) {
            }
            ul.I2(spannableStringBuilder, spannableString32, ">");
            uk5Var2.u(spannableStringBuilder);
            uk5Var2.r0 = new geb(this, uk5Var2, b);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) ul.M(f1422)) < ((float) ul.M(100.0f))) {
            }
            uk5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            kgbVar = this.b;
            if (kgbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            kgb kgbVar322 = this.b;
            if (r8 != 0) {
            }
            uk5Var2.setOnClickListener(new mya(this, (byte) 13));
            uk5Var2.setPadding(ul.M(f), ul.M(f), ul.M(f), ul.M(f));
            this.d.addView(uk5Var2, n0f.c(f1422, -1));
            uk5Var2.w();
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
            } else if (childAt instanceof kgb) {
                kgb kgbVar = (kgb) childAt;
                TL_stories.MediaArea mediaArea = kgbVar.b;
                int measuredWidth = kgbVar.getMeasuredWidth();
                int measuredHeight = kgbVar.getMeasuredHeight();
                kgbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                kgbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                kgbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                kgbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof lgb) {
                lgb lgbVar = (lgb) childAt;
                TL_stories.MediaArea mediaArea2 = lgbVar.a;
                int measuredWidth2 = lgbVar.getMeasuredWidth();
                int measuredHeight2 = lgbVar.getMeasuredHeight();
                lgbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                lgbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                lgbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                lgbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof kgb) {
                kgb kgbVar = (kgb) getChildAt(i3);
                kgbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((kgbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((kgbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof lgb) {
                lgb lgbVar = (lgb) getChildAt(i3);
                lgbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lgbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lgbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uk5 uk5Var;
        if (getChildCount() == 0 || (uk5Var = this.c) == null || !uk5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            uk5 uk5Var2 = this.c;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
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
