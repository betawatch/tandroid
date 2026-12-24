// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q1a {
    public static final Paint C;
    public final int B;
    public final s2a a;
    public final boolean b;
    public final TL_keyboard.PageButton c;
    public int d;
    public int e;
    public final boolean f;
    public final boolean h;
    public final Drawable i;
    public final int j;
    public final int k;
    public final int l;
    public final PorterDuffColorFilter m;
    public PorterDuffColorFilter n;
    public int o;
    public final t2a p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final Runnable t;
    public boolean u;
    public float v;
    public ValueAnimator w;
    public do6 x;
    public boolean y;
    public final Paint g = new Paint(1);
    public final RectF z = new RectF();
    public final RectF A = new RectF();

    static {
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        Paint paint = new Paint();
        C = paint;
        paint.setXfermode(porterDuffXfermode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e3, code lost:
    
        if (kj6.r(((org.telegram.tgnet.tl.TL_keyboard.TL_inlineButtonTypeUrl) r21).url) == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q1a(t2a t2aVar, int i, SpannableStringBuilder spannableStringBuilder, TL_keyboard.PageButton pageButton, TL_keyboard.InlineButtonType inlineButtonType, TL_keyboard.RichButtonStyle richButtonStyle, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Boolean bool, Runnable runnable) {
        f8c f8cVar;
        f8c f8cVar2;
        int i2;
        boolean z6;
        int i3;
        int i4;
        int i5;
        int u0;
        Drawable drawable;
        int u02;
        this.p = t2aVar;
        this.B = Math.max(1, i);
        this.t = runnable;
        this.c = pageButton;
        this.b = z;
        this.q = z2;
        this.r = z3;
        this.f = z5;
        this.s = z4;
        boolean booleanValue = bool != null ? bool.booleanValue() : t2aVar.D();
        f8c f8cVar3 = f8c.h;
        if (richButtonStyle != null) {
            if (richButtonStyle.bg_primary) {
                f8cVar = f8c.n;
            } else if (richButtonStyle.bg_danger) {
                f8cVar = f8c.r;
            } else if (richButtonStyle.bg_success) {
                f8cVar = f8c.s;
            }
            f8cVar2 = f8c.h;
            if (f8cVar == f8cVar2 && z5) {
                f8cVar = f8c.w;
            }
            fx4 fx4Var = new fx4(!booleanValue ? f8cVar.f : f8cVar.c, null);
            fx4Var.c = !z ? 0.5f : 1.0f;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            if (z4) {
                spannableStringBuilder2.setSpan(fx4Var, 0, spannableStringBuilder2.length(), 33);
            } else {
                spannableStringBuilder2.setSpan(new ltc("", (c7c) null), 0, spannableStringBuilder2.length(), 33);
            }
            cn.N2(spannableStringBuilder2);
            Layout.getDesiredWidth(spannableStringBuilder2, t2aVar.w);
            s2a s2aVar = new s2a(t2aVar, spannableStringBuilder2, 100000, Layout.Alignment.ALIGN_CENTER);
            this.a = s2aVar;
            s2aVar.r = true;
            s2aVar.w = true;
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrlAuth)) {
                    if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl)) {
                        if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeWebView)) {
                            i2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeSwitchInline ? R.drawable.mini_inline_switch_16 : inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeBuy ? R.drawable.bot_card : inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? R.drawable.mini_inline_profile_16 : 0;
                        }
                    }
                    i2 = R.drawable.bot_webview;
                }
                i2 = R.drawable.mini_inline_arrow_16;
            } else {
                i2 = R.drawable.mini_inline_copy_16;
            }
            if (i2 != 0) {
                this.i = y50.e(a.b, i2);
            }
            this.e = h();
            h8c h8cVar = t2aVar.D;
            boolean a = h8cVar == null ? h8cVar.a() : l8c.I.o();
            if (booleanValue && a) {
                u02 = l8c.u0(l8c.ob, t2aVar.D);
                int u03 = l8c.u0(l8c.pb, t2aVar.D);
                int u04 = l8c.u0(l8c.qb, t2aVar.D);
                if (u02 == 0 || u03 != 0 || u04 != 0) {
                    z6 = true;
                    if (z6 && f8cVar != f8c.n) {
                        f8cVar = f8cVar2;
                    }
                    i3 = !booleanValue ? f8cVar.d : f8cVar.a;
                    if (booleanValue) {
                        i4 = f8cVar.b;
                        i5 = f8cVar.c;
                    } else {
                        i4 = f8cVar.e;
                        i5 = f8cVar.f;
                    }
                    int u05 = l8c.u0(i5, t2aVar.D);
                    this.h = false;
                    if (z6 || f8cVar != f8c.n) {
                        if (!l8c.e1(i3) || f8cVar == f8c.n) {
                            this.j = l8c.u0(i3, t2aVar.D);
                            if (l8c.e1(i4)) {
                                this.k = or2.f(0.1f, this.j, u05);
                            } else {
                                this.k = l8c.u0(i4, t2aVar.D);
                            }
                        } else {
                            this.j = l8c.q1(f8cVar == f8cVar2 ? 0.08f : 0.1f, l8c.u0(i5, t2aVar.D));
                            this.k = l8c.q1(0.16f, l8c.u0(i5, t2aVar.D));
                        }
                    } else {
                        int u06 = l8c.u0(i5, t2aVar.D);
                        this.k = u06;
                        this.j = u06;
                        this.h = true;
                    }
                    u0 = l8c.u0(i5, t2aVar.D);
                    u0 = z ? l8c.q1(0.5f, u0) : u0;
                    if (u0 == this.l || this.m == null) {
                        this.l = u0;
                        this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
                    }
                    fx4Var.b = i5;
                    runnable.run();
                    drawable = this.i;
                    if (drawable == null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(this.l, PorterDuff.Mode.MULTIPLY));
                        return;
                    }
                    return;
                }
            }
            z6 = false;
            if (z6) {
                f8cVar = f8cVar2;
            }
            if (!booleanValue) {
            }
            if (booleanValue) {
            }
            int u052 = l8c.u0(i5, t2aVar.D);
            this.h = false;
            if (z6) {
            }
            if (l8c.e1(i3)) {
            }
            this.j = l8c.u0(i3, t2aVar.D);
            if (l8c.e1(i4)) {
            }
            u0 = l8c.u0(i5, t2aVar.D);
            if (z) {
            }
            if (u0 == this.l) {
            }
            this.l = u0;
            this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
            fx4Var.b = i5;
            runnable.run();
            drawable = this.i;
            if (drawable == null) {
            }
        }
        f8cVar = f8c.h;
        f8cVar2 = f8c.h;
        if (f8cVar == f8cVar2) {
            f8cVar = f8c.w;
        }
        fx4 fx4Var2 = new fx4(!booleanValue ? f8cVar.f : f8cVar.c, null);
        fx4Var2.c = !z ? 0.5f : 1.0f;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder(spannableStringBuilder);
        if (z4) {
        }
        cn.N2(spannableStringBuilder22);
        Layout.getDesiredWidth(spannableStringBuilder22, t2aVar.w);
        s2a s2aVar2 = new s2a(t2aVar, spannableStringBuilder22, 100000, Layout.Alignment.ALIGN_CENTER);
        this.a = s2aVar2;
        s2aVar2.r = true;
        s2aVar2.w = true;
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
        }
        if (i2 != 0) {
        }
        this.e = h();
        h8c h8cVar2 = t2aVar.D;
        if (h8cVar2 == null) {
        }
        if (booleanValue) {
            u02 = l8c.u0(l8c.ob, t2aVar.D);
            int u032 = l8c.u0(l8c.pb, t2aVar.D);
            int u042 = l8c.u0(l8c.qb, t2aVar.D);
            if (u02 == 0) {
            }
            z6 = true;
            if (z6) {
            }
            if (!booleanValue) {
            }
            if (booleanValue) {
            }
            int u0522 = l8c.u0(i5, t2aVar.D);
            this.h = false;
            if (z6) {
            }
            if (l8c.e1(i3)) {
            }
            this.j = l8c.u0(i3, t2aVar.D);
            if (l8c.e1(i4)) {
            }
            u0 = l8c.u0(i5, t2aVar.D);
            if (z) {
            }
            if (u0 == this.l) {
            }
            this.l = u0;
            this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
            fx4Var2.b = i5;
            runnable.run();
            drawable = this.i;
            if (drawable == null) {
            }
        }
        z6 = false;
        if (z6) {
        }
        if (!booleanValue) {
        }
        if (booleanValue) {
        }
        int u05222 = l8c.u0(i5, t2aVar.D);
        this.h = false;
        if (z6) {
        }
        if (l8c.e1(i3)) {
        }
        this.j = l8c.u0(i3, t2aVar.D);
        if (l8c.e1(i4)) {
        }
        u0 = l8c.u0(i5, t2aVar.D);
        if (z) {
        }
        if (u0 == this.l) {
        }
        this.l = u0;
        this.m = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
        fx4Var2.b = i5;
        runnable.run();
        drawable = this.i;
        if (drawable == null) {
        }
    }

    public final void a(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        Canvas canvas2;
        float f;
        int i5;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.u) {
            float f2 = this.v;
            if (f2 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cn.r) / 100.0f) + f2;
                this.v = min;
                this.v = Utilities.i(min, 1.0f, 0.0f);
                this.t.run();
            }
        }
        boolean z = this.f;
        float f3 = z ? 0.09f : 0.04f;
        float f4 = ((1.0f - this.v) * f3) + (1.0f - f3);
        canvas.save();
        if (f4 != 1.0f) {
            canvas.scale(f4, f4, this.e / 2.0f, c() / 2.0f);
        }
        boolean z2 = this.h;
        boolean z3 = this.s;
        boolean z4 = z2 && !z3;
        int i6 = this.j;
        int i7 = this.k;
        if (z4) {
            canvas.saveLayer(0.0f, 0.0f, this.e, c(), null);
            i4 = i6;
            i3 = i7;
        } else {
            if (this.u) {
                i = i7;
                i2 = i;
            } else {
                i = i6;
                i2 = i7;
            }
            Paint paint = this.g;
            paint.setColor(i);
            if (z3) {
                i3 = i2;
                i4 = i6;
            } else {
                i3 = i2;
                i4 = i6;
                canvas.drawRoundRect(0.0f, 0.0f, this.e, c(), c() / 2.0f, c() / 2.0f, paint);
            }
            b(canvas);
        }
        canvas.save();
        int i8 = i();
        int j = j();
        boolean z5 = k() > Math.max(1, j() - i());
        if (z5) {
            canvas2 = canvas;
            canvas2.saveLayer(i8, -cn.M(10.0f), j, cn.M(10.0f) + c(), null);
        } else {
            canvas2 = canvas;
        }
        canvas2.clipRect(i8, -cn.M(10.0f), j, cn.M(10.0f) + c());
        canvas2.save();
        s2a s2aVar = this.a;
        StaticLayout staticLayout = s2aVar.b;
        ArrayList arrayList = s2aVar.x;
        StaticLayout staticLayout2 = s2aVar.b;
        int i9 = s2aVar.f;
        int lineBaseline = (staticLayout == null || staticLayout.getLineCount() <= 0) ? -1 : staticLayout.getLineBaseline(0);
        boolean z6 = s2aVar.s > 0;
        if (z6) {
            canvas2.translate(l() - i9, (c() - staticLayout2.getHeight()) / 2.0f);
        } else if (lineBaseline <= 0) {
            canvas2.translate(l() - i9, ((c() - staticLayout2.getHeight()) / 2.0f) - cn.M(1.0f));
        } else if (z) {
            canvas2.translate(l() - i9, (-lineBaseline) + ((c() * 43) / 56));
        } else {
            canvas2.translate(l() - i9, (-lineBaseline) + ((c() * 65) / j38.m1));
        }
        s2aVar.d(canvas2, s2aVar.W);
        t2a t2aVar = this.p;
        if (t2aVar.E()) {
            canvas2.translate(0.0f, cn.M(z6 ? 0.0f : z3 ? 0.66f : 2.0f));
            StaticLayout staticLayout3 = s2aVar.b;
            if (z3) {
                int i10 = staticLayout3.getPaint().linkColor;
                if (this.o != i10 || (porterDuffColorFilter = this.n) == null) {
                    this.o = i10;
                    porterDuffColorFilter = new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN);
                    this.n = porterDuffColorFilter;
                }
                f = 2.0f;
                i5 = j;
                co.drawAnimatedEmojis(canvas2, s2aVar.b, s2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                canvas2 = canvas;
            } else {
                f = 2.0f;
                i5 = j;
                canvas2 = canvas;
                co.drawAnimatedEmojis(canvas2, staticLayout3, s2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, this.m);
            }
        } else {
            f = 2.0f;
            i5 = j;
        }
        canvas2.restore();
        if (z5) {
            float c = c();
            RectF rectF = this.A;
            rectF.set(i5 - cn.M(8.0f), 0.0f, i5, c);
            t2aVar.z.l(canvas2, rectF, 2, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        Drawable drawable = this.i;
        if (drawable != null) {
            yx3.d(drawable, this.e - cn.M(12.33f), cn.M(z ? 9.33f : 11.66f), 17);
            drawable.draw(canvas2);
        }
        if (z4) {
            int i11 = this.u ? i3 : i4;
            Paint paint2 = C;
            paint2.setColor(i11);
            canvas2.drawRoundRect(0.0f, 0.0f, this.e, c(), c() / f, c() / f, paint2);
            canvas.restore();
            b(canvas);
        }
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        eg2 eg2Var;
        TL_keyboard.PageButton pageButton = this.c;
        boolean z = (pageButton == null || (eg2Var = this.p.E) == null || !eg2Var.Q0(pageButton)) ? false : true;
        boolean z2 = this.y;
        Runnable runnable = this.t;
        if (z2 != z) {
            this.y = z;
            do6 do6Var = this.x;
            if (z) {
                if (do6Var == null) {
                    do6 do6Var2 = new do6();
                    this.x = do6Var2;
                    do6Var2.D = true;
                    do6Var2.x.setStrokeWidth(cn.O(1.25f));
                } else {
                    do6Var.b = -1L;
                    do6Var.c = -1L;
                }
            } else if (do6Var != null) {
                do6Var.a();
            }
            runnable.run();
        }
        do6 do6Var3 = this.x;
        if (do6Var3 != null) {
            if (z || do6Var3.d()) {
                float strokeWidth = this.x.x.getStrokeWidth();
                float f = this.e;
                float c = c();
                RectF rectF = this.z;
                rectF.set(0.0f, 0.0f, f, c);
                float f2 = strokeWidth / 2.0f;
                rectF.inset(f2, f2);
                this.x.i((c() / 2.0f) - f2);
                this.x.f(rectF);
                do6 do6Var4 = this.x;
                int i = this.l;
                do6Var4.h(l8c.q1(0.07f, i), l8c.q1(0.175f, i), l8c.q1(0.175f, i), l8c.q1(0.42f, i));
                this.x.setAlpha(j38.d4);
                this.x.draw(canvas);
                runnable.run();
            }
        }
    }

    public final int c() {
        boolean z = this.f;
        t2a t2aVar = this.p;
        return cn.M(z ? t2aVar.M * 1.166666f : t2aVar.M + 18);
    }

    public final int d() {
        if (this.i == null) {
            return 0;
        }
        return (cn.M(11.66f) / 2) + cn.M(12.33f);
    }

    public final int e() {
        return Math.min(h(), d() + c());
    }

    public final int f() {
        if (this.s) {
            return 0;
        }
        boolean z = this.q;
        boolean z2 = this.f;
        if (z && z2) {
            return cn.M(4.0f);
        }
        if (z2) {
            return cn.M(7.0f);
        }
        return cn.M(this.i != null ? 26.0f : 20.0f);
    }

    public final int g() {
        if (this.s) {
            return 0;
        }
        boolean z = this.r;
        Drawable drawable = this.i;
        boolean z2 = this.f;
        if (z && z2) {
            return cn.M((drawable != null ? 14 : 0) + 4);
        }
        if (z2) {
            return cn.M((drawable != null ? 14 : 0) + 7);
        }
        return cn.M(drawable != null ? 26.0f : 20.0f);
    }

    public final int h() {
        return Math.min(this.B, g() + f() + k());
    }

    public final int i() {
        if (this.s) {
            return 0;
        }
        return this.f ? f() : cn.M(8.0f);
    }

    public final int j() {
        if (this.s) {
            return this.e;
        }
        return this.e - (this.f ? g() : Math.max(cn.M(8.0f), d()));
    }

    public final int k() {
        s2a s2aVar = this.a;
        return s2aVar.h - s2aVar.f;
    }

    public final float l() {
        if (this.f) {
            return f();
        }
        if (k() > Math.max(1, j() - i())) {
            return i();
        }
        int i = this.e;
        return this.i == null ? (i - k()) / 2.0f : Math.max(Math.min((i - k()) / 2.0f, (this.e - d()) - k()), cn.M(8.0f));
    }

    public final void m(boolean z) {
        if (this.u != z) {
            this.u = z;
            this.t.run();
            if (z) {
                ValueAnimator valueAnimator = this.w;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.w.cancel();
                    this.w = null;
                    return;
                }
                return;
            }
            float f = this.v;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new f99(this, (byte) 16));
                this.w.addListener(new j59((Object) this, (byte) 10));
                ValueAnimator valueAnimator2 = this.w;
                boolean z2 = this.f;
                valueAnimator2.setInterpolator(new OvershootInterpolator(z2 ? 3.5f : 2.0f));
                this.w.setDuration(z2 ? 420L : 350L);
                this.w.start();
            }
        }
    }
}
