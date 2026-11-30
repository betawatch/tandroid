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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class lbb extends FrameLayout implements View.OnClickListener {
    public final lm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public jbb a;
    public jbb b;
    public jh5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final s78 h;
    public final g63 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final lm y;

    public lbb(Context context, s78 s78Var, g63 g63Var) {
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
        this.h = s78Var;
        this.n = g63Var;
        this.y = new lm(s78Var, 0L, 120L, new LinearInterpolator());
        this.E = new lm(s78Var, 0L, 360L, t43.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(rab rabVar) {
        if (rabVar == null || rabVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rabVar.T0.size(); i++) {
            if (((dhc) rabVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((dhc) rabVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, cw3 cw3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, cw3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, cw3 cw3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        jh5 jh5Var = this.c;
        if (jh5Var != null) {
            jh5Var.f(true);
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
                    scb scbVar = new scb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, cw3Var);
                    if (storyItem != null) {
                        scbVar.c(storyItem.views, false);
                    }
                    g1f.a(scbVar);
                    view = scbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    qzc qzcVar = new qzc();
                    qzcVar.c = tL_mediaAreaWeather.emoji;
                    qzcVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    pe6 pe6Var = new pe6(getContext(), gl.p);
                    pe6Var.setMaxWidth(gl.q.x);
                    pe6Var.setIsVideo(true);
                    pe6Var.d(pdc.t0, qzcVar.c);
                    pe6Var.setText(qzcVar.a());
                    pe6Var.e(3, tL_mediaAreaWeather.color);
                    view = new kbb(getContext(), pe6Var, mediaArea);
                } else {
                    view = new jbb(getContext(), this.h, mediaArea);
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
            jbb jbbVar = this.b;
            float d = this.y.d((jbbVar == null || !jbbVar.s || jbbVar.x) ? false : true);
            jbb jbbVar2 = this.b;
            boolean z = jbbVar2 != null && jbbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ep7.d4, 31);
                canvas2.drawColor(pqb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof jbb) {
                        lm lmVar = ((jbb) childAt).a;
                        jbb jbbVar3 = this.b;
                        float d3 = lmVar.d(childAt == jbbVar3 && jbbVar3.s);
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
                    bitmap = ((q78) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(pqb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    jbb jbbVar4 = this.a;
                    float S1 = gl.S1(1.0f, (jbbVar4.y ? jbbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = gl.P;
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
        } else if (view instanceof jbb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((jbb) view).a(canvas);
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
            if (childAt instanceof jbb) {
                jbb jbbVar = (jbb) childAt;
                ibb ibbVar = jbbVar.I;
                if (jbbVar.w) {
                    gl.r(ibbVar);
                    gl.e3(ibbVar, 400L);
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
    /* JADX WARN: Removed duplicated region for block: B:119:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0478  */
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
        jbb jbbVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof jbb) {
            byte b = 12;
            int i2 = 3;
            byte b2 = 1;
            int i3 = 0;
            if (view instanceof scb) {
                scb scbVar = (scb) view;
                TL_stories.MediaArea mediaArea = scbVar.b;
                m88 m88Var = ((q78) this).J;
                boolean z2 = m88Var.m1;
                l88 l88Var = m88Var.y1;
                if (!z2 && l88Var.a != null) {
                    e79 d = e79.d(mediaArea.reaction);
                    if (!d.equals(e79.d(l88Var.a.sent_reaction))) {
                        m88Var.E0(d);
                    }
                }
                scbVar.performHapticFeedback(3);
                scbVar.L.a.w0(false);
                cw3 cw3Var = m88Var.U0;
                Random random = cw3Var.h;
                FrameLayout frameLayout = cw3Var.H;
                ArrayList arrayList2 = cw3Var.G;
                if (arrayList2.size() <= 12) {
                    e79 d2 = e79.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = y57.U(vl.e(cw3Var.b, d2.g));
                    }
                    float measuredHeight = scbVar.getMeasuredHeight();
                    float measuredWidth = scbVar.getMeasuredWidth();
                    View view2 = (View) scbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = cw3.p(str);
                    int hashCode = scbVar.hashCode();
                    boolean z3 = scbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = cw3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            bw3 bw3Var = (bw3) b00.g(1, arrayList);
                            bw3Var.getClass();
                            bw3Var.e = f5;
                            bw3Var.d = f4;
                            bw3Var.a = scbVar.getTranslationX() - (bw3Var.d / 2.0f);
                            float translationY = scbVar.getTranslationY();
                            float f6 = bw3Var.d;
                            bw3Var.b = translationY - (1.5f * f6);
                            boolean z4 = bw3Var.m;
                            float f7 = bw3Var.a;
                            if (z4) {
                                bw3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                bw3Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || scbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        cw3 cw3Var2 = cw3Var;
                        if (((bw3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        cw3Var = cw3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    cw3 cw3Var3 = cw3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i4 < 4) {
                        bw3 bw3Var2 = new bw3();
                        bw3Var2.j = xl.a(scbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!bw3Var2.i) {
                            bw3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            bw3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        bw3Var2.p = i;
                        bw3Var2.q = null;
                        bw3Var2.k = d2.g;
                        bw3Var2.m = z;
                        bw3Var2.e = f5;
                        bw3Var2.d = f12;
                        bw3Var2.a = scbVar.getTranslationX() - (bw3Var2.d / 2.0f);
                        float translationY2 = scbVar.getTranslationY();
                        float f13 = bw3Var2.d;
                        bw3Var2.b = translationY2 - (1.5f * f13);
                        bw3Var2.a = ((-f13) * 1.8f) + bw3Var2.a;
                        if (cw3Var3.n) {
                            bw3Var2.j.f(frameLayout);
                        }
                        arrayList.add(bw3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                gl.e3(new ibb(this, r8), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((q78) this).I.L(new cv1(bundle));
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
                    n01.u(getContext(), "https://" + ce7.s1(pdc.t0).N2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                et8 et8Var = new et8(i2, b2);
                et8Var.w = true;
                et8Var.T0 = this.b.b;
                et8Var.setResourceProvider(this.n);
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
                    et8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                et8Var.V0 = false;
                et8Var.F0(new y57(pdc.t0, tL_message, false, false));
                ((q78) this).I.L(et8Var);
                this.b = null;
                invalidate();
                return;
            }
            jbb jbbVar2 = (jbb) view;
            this.a = jbbVar2;
            this.b = jbbVar2;
            invalidate();
            jh5 jh5Var = this.c;
            if (jh5Var != null) {
                jh5Var.f(true);
                this.c = null;
            }
            jh5 jh5Var2 = new jh5(getContext(), 0);
            Paint paint = new Paint(1);
            jh5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(jh5Var2.w));
            hf0 hf0Var = new hf0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new ih5(jh5Var2, r8));
            jh5Var2.b0 = hf0Var;
            hf0Var.setCallback(jh5Var2);
            jh5Var2.p(0.0f, this.b.getTranslationX() - gl.M(8.0f));
            jh5Var2.d = 5000L;
            this.c = jh5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131744093, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131744094, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        fn2 fn2Var = new fn2(R.drawable.photos_arrow, 0);
                        float M = gl.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = gl.M(objArr != false ? 0.0f : 1.0f);
                        fn2Var.r = M;
                        fn2Var.s = M2;
                        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        fn2 fn2Var2 = new fn2(R.drawable.attach_arrow_right, 0);
                        float M3 = gl.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = gl.M(objArr != false ? 0.0f : 1.0f);
                        fn2Var2.r = M3;
                        fn2Var2.s = M4;
                        fn2Var2.I = -1.0f;
                        fn2Var2.J = 1.0f;
                        spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 33);
                        if (gl.K1(spannableStringBuilder)) {
                        }
                        gl.H2(spannableStringBuilder, spannableString, ">");
                        jh5Var2.u(spannableStringBuilder);
                        jh5Var2.r0 = new h0b(this, jh5Var2, (byte) 29);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) gl.M(f14)) < ((float) gl.M(100.0f))) {
                        }
                        jh5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        jbbVar = this.b;
                        if (jbbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        jbb jbbVar3 = this.b;
                        if (r8 != 0) {
                        }
                        jh5Var2.setOnClickListener(new ava(this, b));
                        jh5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                        this.d.addView(jh5Var2, que.c(f14, -1));
                        jh5Var2.w();
                        b(true);
                    }
                    jh5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131744239, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), gl.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(pqb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new qe8(b2), length, spannableStringBuilder.length(), 33);
                    jh5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    fn2 fn2Var3 = new fn2(R.drawable.photos_arrow, 0);
                    float M5 = gl.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = gl.M(objArr != false ? 0.0f : 1.0f);
                    fn2Var3.r = M5;
                    fn2Var3.s = M22;
                    spannableString3.setSpan(fn2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    fn2 fn2Var22 = new fn2(R.drawable.attach_arrow_right, 0);
                    float M32 = gl.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = gl.M(objArr != false ? 0.0f : 1.0f);
                    fn2Var22.r = M32;
                    fn2Var22.s = M42;
                    fn2Var22.I = -1.0f;
                    fn2Var22.J = 1.0f;
                    spannableString22.setSpan(fn2Var22, 0, spannableString22.length(), 33);
                    if (gl.K1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    gl.H2(spannableStringBuilder, spannableString3, ">");
                    jh5Var2.u(spannableStringBuilder);
                    jh5Var2.r0 = new h0b(this, jh5Var2, (byte) 29);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) gl.M(f142)) < ((float) gl.M(100.0f)) ? (byte) 1 : (byte) 0;
                    jh5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    jbbVar = this.b;
                    if ((jbbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (jbbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - gl.M(f142) >= gl.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + jbbVar.getTranslationY() <= getMeasuredHeight() - gl.M(120.0f))) {
                        jbb jbbVar32 = this.b;
                        if (r8 != 0) {
                            jh5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + jbbVar32.getTranslationY());
                        } else {
                            jh5Var2.setTranslationY((jbbVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - gl.M(f142));
                        }
                    } else {
                        jh5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    jh5Var2.setOnClickListener(new ava(this, b));
                    jh5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                    this.d.addView(jh5Var2, que.c(f142, -1));
                    jh5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) sc6.M0(2131744095, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            fn2 fn2Var32 = new fn2(R.drawable.photos_arrow, 0);
            float M52 = gl.M(objArr != false ? 1.0f : 2.0f);
            float M222 = gl.M(objArr != false ? 0.0f : 1.0f);
            fn2Var32.r = M52;
            fn2Var32.s = M222;
            spannableString32.setSpan(fn2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            fn2 fn2Var222 = new fn2(R.drawable.attach_arrow_right, 0);
            float M322 = gl.M(objArr != false ? -1.0f : -2.0f);
            float M422 = gl.M(objArr != false ? 0.0f : 1.0f);
            fn2Var222.r = M322;
            fn2Var222.s = M422;
            fn2Var222.I = -1.0f;
            fn2Var222.J = 1.0f;
            spannableString222.setSpan(fn2Var222, 0, spannableString222.length(), 33);
            if (gl.K1(spannableStringBuilder)) {
            }
            gl.H2(spannableStringBuilder, spannableString32, ">");
            jh5Var2.u(spannableStringBuilder);
            jh5Var2.r0 = new h0b(this, jh5Var2, (byte) 29);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) gl.M(f1422)) < ((float) gl.M(100.0f))) {
            }
            jh5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            jbbVar = this.b;
            if (jbbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            jbb jbbVar322 = this.b;
            if (r8 != 0) {
            }
            jh5Var2.setOnClickListener(new ava(this, b));
            jh5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
            this.d.addView(jh5Var2, que.c(f1422, -1));
            jh5Var2.w();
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
            } else if (childAt instanceof jbb) {
                jbb jbbVar = (jbb) childAt;
                TL_stories.MediaArea mediaArea = jbbVar.b;
                int measuredWidth = jbbVar.getMeasuredWidth();
                int measuredHeight = jbbVar.getMeasuredHeight();
                jbbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                jbbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                jbbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                jbbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof kbb) {
                kbb kbbVar = (kbb) childAt;
                TL_stories.MediaArea mediaArea2 = kbbVar.a;
                int measuredWidth2 = kbbVar.getMeasuredWidth();
                int measuredHeight2 = kbbVar.getMeasuredHeight();
                kbbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                kbbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                kbbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                kbbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof jbb) {
                jbb jbbVar = (jbb) getChildAt(i3);
                jbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((jbbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((jbbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof kbb) {
                kbb kbbVar = (kbb) getChildAt(i3);
                kbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((kbbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((kbbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jh5 jh5Var;
        if (getChildCount() == 0 || (jh5Var = this.c) == null || !jh5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            jh5 jh5Var2 = this.c;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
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
