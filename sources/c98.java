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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c98 extends lf0 implements ss3 {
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
    public xm7 S;
    public int T;
    public wyb U;
    public int V;

    @Override // ss3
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

    @Override // ss3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // ss3
    public int getObserverTag() {
        return this.T;
    }

    @Override // ss3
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

    @Override // lf0, android.view.View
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
    @Override // lf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        zyb zybVar;
        int i3;
        int i4;
        zyb zybVar2;
        int i5;
        int i6;
        zyb zybVar3;
        int i7;
        float f;
        xm7 xm7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        wyb wybVar = this.U;
        float f2 = wybVar.a.d.n1;
        this.a.P(null);
        zyb zybVar4 = wybVar.a.d;
        if (zybVar4.b == 2) {
            i = zybVar4.b1;
        } else {
            int D0 = jwb.D0(jwb.Ee);
            i = (int) zybVar4.w.j;
            if (i == 0) {
                i2 = D0;
                zybVar = wybVar.a.d;
                if (zybVar.b != 2) {
                    i3 = zybVar.d1;
                } else {
                    int D02 = jwb.D0(jwb.Fe);
                    i3 = (int) zybVar.w.k;
                    if (i3 == 0) {
                        i4 = D02;
                        zybVar2 = wybVar.a.d;
                        if (zybVar2.b == 2) {
                            i5 = zybVar2.e1;
                        } else {
                            int D03 = jwb.D0(jwb.Ge);
                            i5 = (int) zybVar2.w.l;
                            if (i5 == 0) {
                                i6 = D03;
                                zybVar3 = wybVar.a.d;
                                if (zybVar3.b != 2) {
                                    i7 = zybVar3.f1;
                                } else {
                                    int D04 = jwb.D0(jwb.He);
                                    i7 = (int) zybVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = D04;
                                    }
                                }
                                zyb zybVar5 = wybVar.a.d;
                                int i8 = zybVar5.b != 2 ? zybVar5.j1 : zybVar5.w.n;
                                int i9 = zybVar5.m1;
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
                                        xm7 xm7Var2 = this.S;
                                        if (xm7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            xm7Var2.p(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            xm7 xm7Var3 = new xm7(false, i2, i4, i6, i11);
                                            this.S = xm7Var3;
                                            xm7Var3.U = am.M(6.0f);
                                            xm7Var3.h();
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(wybVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = gf0.d(gf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                xm7Var = this.S;
                                if (xm7Var == null) {
                                    xm7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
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
                        zybVar3 = wybVar.a.d;
                        if (zybVar3.b != 2) {
                        }
                        zyb zybVar52 = wybVar.a.d;
                        if (zybVar52.b != 2) {
                        }
                        int i92 = zybVar52.m1;
                        if (i4 != 0) {
                        }
                        xm7Var = this.S;
                        if (xm7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                zybVar2 = wybVar.a.d;
                if (zybVar2.b == 2) {
                }
                i6 = i5;
                zybVar3 = wybVar.a.d;
                if (zybVar3.b != 2) {
                }
                zyb zybVar522 = wybVar.a.d;
                if (zybVar522.b != 2) {
                }
                int i922 = zybVar522.m1;
                if (i4 != 0) {
                }
                xm7Var = this.S;
                if (xm7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        zybVar = wybVar.a.d;
        if (zybVar.b != 2) {
        }
        i4 = i3;
        zybVar2 = wybVar.a.d;
        if (zybVar2.b == 2) {
        }
        i6 = i5;
        zybVar3 = wybVar.a.d;
        if (zybVar3.b != 2) {
        }
        zyb zybVar5222 = wybVar.a.d;
        if (zybVar5222.b != 2) {
        }
        int i9222 = zybVar5222.m1;
        if (i4 != 0) {
        }
        xm7Var = this.S;
        if (xm7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(am.M(100.0f), am.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        c98 c98Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            c98Var = this;
            c98Var.i(1, 0L, vs5.c(gf4.x(tL_wallPaper.document.thumbs, am.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            c98Var = this;
            c98Var.setImageDrawable(null);
        }
        c98Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = gf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            gf4.H(i);
            L = gf4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof zt6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            zt6 zt6Var = (zt6) obj;
            TLRPC.Photo photo = zt6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = gf4.x(photo.sizes, this.V, true, null, false);
                gf4.H(i);
                L = gf4.L(x, null, true, true);
                str = gf4.s(null, x);
            } else {
                L = us5.w(zt6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            us3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        us3.q(i).a(str, null, this);
        gf4.H(i).U(str);
        Float s2 = us5.z().s(str);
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

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
