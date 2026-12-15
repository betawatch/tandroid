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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ha8 extends mf0 implements it3 {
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
    public xn7 S;
    public int T;
    public t0c U;
    public int V;

    @Override // it3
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

    @Override // it3
    public final void O(String str) {
        this.I.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // it3
    public int getObserverTag() {
        return this.T;
    }

    @Override // it3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // mf0, android.view.View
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
    @Override // mf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        w0c w0cVar;
        int i3;
        int i4;
        w0c w0cVar2;
        int i5;
        int i6;
        w0c w0cVar3;
        int i7;
        float f;
        xn7 xn7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        t0c t0cVar = this.U;
        float f2 = t0cVar.a.d.n1;
        this.a.P(null);
        w0c w0cVar4 = t0cVar.a.d;
        if (w0cVar4.b == 2) {
            i = w0cVar4.b1;
        } else {
            int B0 = cyb.B0(cyb.ye);
            i = (int) w0cVar4.w.j;
            if (i == 0) {
                i2 = B0;
                w0cVar = t0cVar.a.d;
                if (w0cVar.b != 2) {
                    i3 = w0cVar.d1;
                } else {
                    int B02 = cyb.B0(cyb.ze);
                    i3 = (int) w0cVar.w.k;
                    if (i3 == 0) {
                        i4 = B02;
                        w0cVar2 = t0cVar.a.d;
                        if (w0cVar2.b == 2) {
                            i5 = w0cVar2.e1;
                        } else {
                            int B03 = cyb.B0(cyb.Ae);
                            i5 = (int) w0cVar2.w.l;
                            if (i5 == 0) {
                                i6 = B03;
                                w0cVar3 = t0cVar.a.d;
                                if (w0cVar3.b != 2) {
                                    i7 = w0cVar3.f1;
                                } else {
                                    int B04 = cyb.B0(cyb.Be);
                                    i7 = (int) w0cVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = B04;
                                    }
                                }
                                w0c w0cVar5 = t0cVar.a.d;
                                int i8 = w0cVar5.b != 2 ? w0cVar5.j1 : w0cVar5.w.n;
                                int i9 = w0cVar5.m1;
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
                                        xn7 xn7Var2 = this.S;
                                        if (xn7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            xn7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            xn7 xn7Var3 = new xn7(false, i2, i4, i6, i11);
                                            this.S = xn7Var3;
                                            xn7Var3.U = bm.M(6.0f);
                                            xn7Var3.i();
                                            this.S.t(this);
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(t0cVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = hf0.d(hf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                xn7Var = this.S;
                                if (xn7Var == null) {
                                    xn7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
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
                        w0cVar3 = t0cVar.a.d;
                        if (w0cVar3.b != 2) {
                        }
                        w0c w0cVar52 = t0cVar.a.d;
                        if (w0cVar52.b != 2) {
                        }
                        int i92 = w0cVar52.m1;
                        if (i4 != 0) {
                        }
                        xn7Var = this.S;
                        if (xn7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                w0cVar2 = t0cVar.a.d;
                if (w0cVar2.b == 2) {
                }
                i6 = i5;
                w0cVar3 = t0cVar.a.d;
                if (w0cVar3.b != 2) {
                }
                w0c w0cVar522 = t0cVar.a.d;
                if (w0cVar522.b != 2) {
                }
                int i922 = w0cVar522.m1;
                if (i4 != 0) {
                }
                xn7Var = this.S;
                if (xn7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        w0cVar = t0cVar.a.d;
        if (w0cVar.b != 2) {
        }
        i4 = i3;
        w0cVar2 = t0cVar.a.d;
        if (w0cVar2.b == 2) {
        }
        i6 = i5;
        w0cVar3 = t0cVar.a.d;
        if (w0cVar3.b != 2) {
        }
        w0c w0cVar5222 = t0cVar.a.d;
        if (w0cVar5222.b != 2) {
        }
        int i9222 = w0cVar5222.m1;
        if (i4 != 0) {
        }
        xn7Var = this.S;
        if (xn7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(100.0f), bm.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        ha8 ha8Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            ha8Var = this;
            ha8Var.h(1, 0L, st5.c(wf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            ha8Var = this;
            ha8Var.setImageDrawable(null);
        }
        ha8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = wf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            wf4.H(i);
            L = wf4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof xu6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            xu6 xu6Var = (xu6) obj;
            TLRPC.Photo photo = xu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = wf4.x(photo.sizes, this.V, true, null, false);
                wf4.H(i);
                L = wf4.L(x, null, true, true);
                str = wf4.s(null, x);
            } else {
                L = rt5.w(xu6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            kt3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        kt3.q(i).a(str, null, this);
        wf4.H(i).U(str);
        Float s2 = rt5.z().s(str);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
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

    @Override // it3
    public final void m(long j, long j2) {
    }
}
