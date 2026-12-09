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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m98 extends lf0 implements us3 {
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
    public kn7 S;
    public int T;
    public azb U;
    public int V;

    @Override // us3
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

    @Override // us3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // us3
    public int getObserverTag() {
        return this.T;
    }

    @Override // us3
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
        dzb dzbVar;
        int i3;
        int i4;
        dzb dzbVar2;
        int i5;
        int i6;
        dzb dzbVar3;
        int i7;
        float f;
        kn7 kn7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        azb azbVar = this.U;
        float f2 = azbVar.a.d.n1;
        this.a.P(null);
        dzb dzbVar4 = azbVar.a.d;
        if (dzbVar4.b == 2) {
            i = dzbVar4.b1;
        } else {
            int D0 = nwb.D0(nwb.Ee);
            i = (int) dzbVar4.w.j;
            if (i == 0) {
                i2 = D0;
                dzbVar = azbVar.a.d;
                if (dzbVar.b != 2) {
                    i3 = dzbVar.d1;
                } else {
                    int D02 = nwb.D0(nwb.Fe);
                    i3 = (int) dzbVar.w.k;
                    if (i3 == 0) {
                        i4 = D02;
                        dzbVar2 = azbVar.a.d;
                        if (dzbVar2.b == 2) {
                            i5 = dzbVar2.e1;
                        } else {
                            int D03 = nwb.D0(nwb.Ge);
                            i5 = (int) dzbVar2.w.l;
                            if (i5 == 0) {
                                i6 = D03;
                                dzbVar3 = azbVar.a.d;
                                if (dzbVar3.b != 2) {
                                    i7 = dzbVar3.f1;
                                } else {
                                    int D04 = nwb.D0(nwb.He);
                                    i7 = (int) dzbVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = D04;
                                    }
                                }
                                dzb dzbVar5 = azbVar.a.d;
                                int i8 = dzbVar5.b != 2 ? dzbVar5.j1 : dzbVar5.w.n;
                                int i9 = dzbVar5.m1;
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
                                        kn7 kn7Var2 = this.S;
                                        if (kn7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            kn7Var2.p(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            kn7 kn7Var3 = new kn7(false, i2, i4, i6, i11);
                                            this.S = kn7Var3;
                                            kn7Var3.U = bm.M(6.0f);
                                            kn7Var3.h();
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(azbVar.a.d.l1, PorterDuff.Mode.SRC_IN);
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
                                kn7Var = this.S;
                                if (kn7Var == null) {
                                    kn7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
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
                        dzbVar3 = azbVar.a.d;
                        if (dzbVar3.b != 2) {
                        }
                        dzb dzbVar52 = azbVar.a.d;
                        if (dzbVar52.b != 2) {
                        }
                        int i92 = dzbVar52.m1;
                        if (i4 != 0) {
                        }
                        kn7Var = this.S;
                        if (kn7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                dzbVar2 = azbVar.a.d;
                if (dzbVar2.b == 2) {
                }
                i6 = i5;
                dzbVar3 = azbVar.a.d;
                if (dzbVar3.b != 2) {
                }
                dzb dzbVar522 = azbVar.a.d;
                if (dzbVar522.b != 2) {
                }
                int i922 = dzbVar522.m1;
                if (i4 != 0) {
                }
                kn7Var = this.S;
                if (kn7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        dzbVar = azbVar.a.d;
        if (dzbVar.b != 2) {
        }
        i4 = i3;
        dzbVar2 = azbVar.a.d;
        if (dzbVar2.b == 2) {
        }
        i6 = i5;
        dzbVar3 = azbVar.a.d;
        if (dzbVar3.b != 2) {
        }
        dzb dzbVar5222 = azbVar.a.d;
        if (dzbVar5222.b != 2) {
        }
        int i9222 = dzbVar5222.m1;
        if (i4 != 0) {
        }
        kn7Var = this.S;
        if (kn7Var == null) {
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
        m98 m98Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            m98Var = this;
            m98Var.i(1, 0L, ws5.c(hf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            m98Var = this;
            m98Var.setImageDrawable(null);
        }
        m98Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = hf4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            hf4.H(i);
            L = hf4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof lu6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            lu6 lu6Var = (lu6) obj;
            TLRPC.Photo photo = lu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = hf4.x(photo.sizes, this.V, true, null, false);
                hf4.H(i);
                L = hf4.L(x, null, true, true);
                str = hf4.s(null, x);
            } else {
                L = vs5.w(lu6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            ws3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ws3.q(i).a(str, null, this);
        hf4.H(i).U(str);
        Float s2 = vs5.z().s(str);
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

    @Override // us3
    public final void m(long j, long j2) {
    }
}
