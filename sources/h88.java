// default package

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h88 extends gf0 implements qs3 {
    public RectF H;
    public RadialProgress2 I;
    public TLRPC.TL_wallPaper J;
    public int K;
    public LinearGradient L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public Paint R;
    public em7 S;
    public int T;
    public gyb U;
    public int V;

    @Override // qs3
    public final void C(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        if (z) {
            this.I.setIcon(4, false, true);
        } else {
            v(tL_wallPaper2, true, z);
        }
    }

    @Override // qs3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // qs3
    public int getObserverTag() {
        return this.T;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.o(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // gf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    @Override // gf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        jyb jybVar;
        int i3;
        int i4;
        jyb jybVar2;
        int i5;
        int i6;
        jyb jybVar3;
        int i7;
        float f;
        em7 em7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        gyb gybVar = this.U;
        float f2 = gybVar.a.d.n1;
        this.a.P(null);
        jyb jybVar4 = gybVar.a.d;
        if (jybVar4.b == 2) {
            i = jybVar4.b1;
        } else {
            int D0 = svb.D0(svb.Ee);
            i = (int) jybVar4.w.j;
            if (i == 0) {
                i2 = D0;
                jybVar = gybVar.a.d;
                if (jybVar.b != 2) {
                    i3 = jybVar.d1;
                } else {
                    int D02 = svb.D0(svb.Fe);
                    i3 = (int) jybVar.w.k;
                    if (i3 == 0) {
                        i4 = D02;
                        jybVar2 = gybVar.a.d;
                        if (jybVar2.b == 2) {
                            i5 = jybVar2.e1;
                        } else {
                            int D03 = svb.D0(svb.Ge);
                            i5 = (int) jybVar2.w.l;
                            if (i5 == 0) {
                                i6 = D03;
                                jybVar3 = gybVar.a.d;
                                if (jybVar3.b != 2) {
                                    i7 = jybVar3.f1;
                                } else {
                                    int D04 = svb.D0(svb.He);
                                    i7 = (int) jybVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = D04;
                                    }
                                }
                                jyb jybVar5 = gybVar.a.d;
                                int i8 = jybVar5.b != 2 ? jybVar5.j1 : jybVar5.w.n;
                                int i9 = jybVar5.m1;
                                if (i4 != 0) {
                                    f = 0.0f;
                                    this.L = null;
                                    this.S = null;
                                    this.a.W(null);
                                } else if (this.L != null && i2 == this.M && i4 == this.N && i6 == this.O && i7 == this.P && i8 == this.Q) {
                                    f = 0.0f;
                                } else {
                                    this.M = i2;
                                    this.N = i4;
                                    this.O = i6;
                                    this.P = i7;
                                    this.Q = i8;
                                    if (i6 != 0) {
                                        this.L = null;
                                        em7 em7Var2 = this.S;
                                        if (em7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            em7Var2.p(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            em7 em7Var3 = new em7(false, i2, i4, i6, i11);
                                            this.S = em7Var3;
                                            em7Var3.U = ul.M(6.0f);
                                            em7Var3.h();
                                            this.S.s(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f2 < f) {
                                            imageReceiver.W(this.S.h);
                                        } else {
                                            imageReceiver.W(null);
                                            int i12 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i12 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.P(blendMode);
                                            } else {
                                                imageReceiver2.p1 = new PorterDuffColorFilter(gybVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = bf0.d(bf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                em7Var = this.S;
                                if (em7Var == null) {
                                    em7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
                                }
                                super.onDraw(canvas);
                                if (radialProgress2.i.q == 4) {
                                    radialProgress2.setColors(i9, i9, -1, -1);
                                    radialProgress2.draw(canvas);
                                    return;
                                }
                                return;
                            }
                        }
                        i6 = i5;
                        jybVar3 = gybVar.a.d;
                        if (jybVar3.b != 2) {
                        }
                        jyb jybVar52 = gybVar.a.d;
                        if (jybVar52.b != 2) {
                        }
                        int i92 = jybVar52.m1;
                        if (i4 != 0) {
                        }
                        em7Var = this.S;
                        if (em7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                jybVar2 = gybVar.a.d;
                if (jybVar2.b == 2) {
                }
                i6 = i5;
                jybVar3 = gybVar.a.d;
                if (jybVar3.b != 2) {
                }
                jyb jybVar522 = gybVar.a.d;
                if (jybVar522.b != 2) {
                }
                int i922 = jybVar522.m1;
                if (i4 != 0) {
                }
                em7Var = this.S;
                if (em7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        jybVar = gybVar.a.d;
        if (jybVar.b != 2) {
        }
        i4 = i3;
        jybVar2 = gybVar.a.d;
        if (jybVar2.b == 2) {
        }
        i6 = i5;
        jybVar3 = gybVar.a.d;
        if (jybVar3.b != 2) {
        }
        jyb jybVar5222 = gybVar.a.d;
        if (jybVar5222.b != 2) {
        }
        int i9222 = jybVar5222.m1;
        if (i4 != 0) {
        }
        em7Var = this.S;
        if (em7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ul.M(100.0f), ul.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        h88 h88Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            h88Var = this;
            h88Var.i(1, 0L, sr5.c(df4.x(tL_wallPaper.document.thumbs, ul.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            h88Var = this;
            h88Var.setImageDrawable(null);
        }
        h88Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = df4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            df4.H(i);
            L = df4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof gt6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            gt6 gt6Var = (gt6) obj;
            TLRPC.Photo photo = gt6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = df4.x(photo.sizes, this.V, true, null, false);
                df4.H(i);
                L = df4.L(x, null, true, true);
                str = df4.s(null, x);
            } else {
                L = rr5.w(gt6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            ss3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ss3.q(i).a(str, null, this);
        df4.H(i).U(str);
        Float s2 = rr5.z().s(str);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            this.I.setIcon(4, false, z);
        } else {
            v(tL_wallPaper, false, z);
        }
        super.invalidate();
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
