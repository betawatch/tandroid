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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b68 extends ne0 implements qr3 {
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
    public tk7 S;
    public int T;
    public rvb U;
    public int V;

    @Override // qr3
    public final void B(boolean z) {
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

    @Override // qr3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // qr3
    public int getObserverTag() {
        return this.T;
    }

    @Override // qr3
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

    @Override // ne0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    @Override // ne0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        uvb uvbVar;
        int i3;
        int i4;
        uvb uvbVar2;
        int i5;
        int i6;
        uvb uvbVar3;
        int i7;
        int i8;
        tk7 tk7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        rvb rvbVar = this.U;
        float f = rvbVar.a.d.n1;
        this.a.P(null);
        uvb uvbVar4 = rvbVar.a.d;
        if (uvbVar4.b == 2) {
            i = uvbVar4.b1;
        } else {
            int C0 = etb.C0(etb.Ee);
            i = (int) uvbVar4.w.j;
            if (i == 0) {
                i2 = C0;
                uvbVar = rvbVar.a.d;
                if (uvbVar.b != 2) {
                    i3 = uvbVar.d1;
                } else {
                    int C02 = etb.C0(etb.Fe);
                    i3 = (int) uvbVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        uvbVar2 = rvbVar.a.d;
                        if (uvbVar2.b == 2) {
                            i5 = uvbVar2.e1;
                        } else {
                            int C03 = etb.C0(etb.Ge);
                            i5 = (int) uvbVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                uvbVar3 = rvbVar.a.d;
                                if (uvbVar3.b != 2) {
                                    i7 = uvbVar3.f1;
                                } else {
                                    int C04 = etb.C0(etb.He);
                                    i7 = (int) uvbVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                uvb uvbVar5 = rvbVar.a.d;
                                int i9 = uvbVar5.b != 2 ? uvbVar5.j1 : uvbVar5.w.n;
                                int i10 = uvbVar5.m1;
                                if (i4 != 0) {
                                    i8 = i2;
                                    this.L = null;
                                    this.S = null;
                                    this.a.W(null);
                                } else if (this.L != null && i2 == this.M && i4 == this.N && i6 == this.O && i7 == this.P && i9 == this.Q) {
                                    i8 = i2;
                                } else {
                                    this.M = i2;
                                    this.N = i4;
                                    this.O = i6;
                                    this.P = i7;
                                    this.Q = i9;
                                    if (i6 != 0) {
                                        this.L = null;
                                        tk7 tk7Var2 = this.S;
                                        if (tk7Var2 != null) {
                                            i8 = i2;
                                            tk7Var2.n(false, i8, i4, i6, i7);
                                        } else {
                                            tk7 tk7Var3 = new tk7(i2, i4, i6, i7, true, false);
                                            i8 = i2;
                                            this.S = tk7Var3;
                                            tk7Var3.u(gl.M(6.0f));
                                            this.S.p(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f < 0.0f) {
                                            imageReceiver.W(this.S.k);
                                        } else {
                                            imageReceiver.W(null);
                                            int i11 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i11 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.P(blendMode);
                                            } else {
                                                imageReceiver2.p1 = new PorterDuffColorFilter(rvbVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        i8 = i2;
                                        Rect d = ie0.d(ie0.c(i9), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i8, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                tk7Var = this.S;
                                if (tk7Var == null) {
                                    tk7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i8);
                                    }
                                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
                                }
                                super.onDraw(canvas);
                                if (radialProgress2.i.q == 4) {
                                    radialProgress2.setColors(i10, i10, -1, -1);
                                    radialProgress2.draw(canvas);
                                    return;
                                }
                                return;
                            }
                        }
                        i6 = i5;
                        uvbVar3 = rvbVar.a.d;
                        if (uvbVar3.b != 2) {
                        }
                        uvb uvbVar52 = rvbVar.a.d;
                        if (uvbVar52.b != 2) {
                        }
                        int i102 = uvbVar52.m1;
                        if (i4 != 0) {
                        }
                        tk7Var = this.S;
                        if (tk7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                uvbVar2 = rvbVar.a.d;
                if (uvbVar2.b == 2) {
                }
                i6 = i5;
                uvbVar3 = rvbVar.a.d;
                if (uvbVar3.b != 2) {
                }
                uvb uvbVar522 = rvbVar.a.d;
                if (uvbVar522.b != 2) {
                }
                int i1022 = uvbVar522.m1;
                if (i4 != 0) {
                }
                tk7Var = this.S;
                if (tk7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        uvbVar = rvbVar.a.d;
        if (uvbVar.b != 2) {
        }
        i4 = i3;
        uvbVar2 = rvbVar.a.d;
        if (uvbVar2.b == 2) {
        }
        i6 = i5;
        uvbVar3 = rvbVar.a.d;
        if (uvbVar3.b != 2) {
        }
        uvb uvbVar5222 = rvbVar.a.d;
        if (uvbVar5222.b != 2) {
        }
        int i10222 = uvbVar5222.m1;
        if (i4 != 0) {
        }
        tk7Var = this.S;
        if (tk7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(100.0f), gl.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        b68 b68Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            b68Var = this;
            b68Var.i(1, 0L, iq5.c(ud4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            b68Var = this;
            b68Var.setImageDrawable(null);
        }
        b68Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = ud4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ud4.H(i);
            L = ud4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof vr6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            vr6 vr6Var = (vr6) obj;
            TLRPC.Photo photo = vr6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = ud4.x(photo.sizes, this.V, true, null, false);
                ud4.H(i);
                L = ud4.L(x, null, true, true);
                str = ud4.s(null, x);
            } else {
                L = hq5.w(vr6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            sr3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        sr3.q(i).a(str, null, this);
        ud4.H(i).U(str);
        Float s2 = hq5.z().s(str);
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

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
