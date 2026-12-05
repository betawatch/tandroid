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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a88 extends bf0 implements ms3 {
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
    public yl7 S;
    public int T;
    public zxb U;
    public int V;

    @Override // ms3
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

    @Override // ms3
    public final void O(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // ms3
    public int getObserverTag() {
        return this.T;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.o(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // bf0, android.view.View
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
    @Override // bf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        cyb cybVar;
        int i3;
        int i4;
        cyb cybVar2;
        int i5;
        int i6;
        cyb cybVar3;
        int i7;
        float f;
        yl7 yl7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        zxb zxbVar = this.U;
        float f2 = zxbVar.a.d.n1;
        this.a.P(null);
        cyb cybVar4 = zxbVar.a.d;
        if (cybVar4.b == 2) {
            i = cybVar4.b1;
        } else {
            int C0 = lvb.C0(lvb.Ee);
            i = (int) cybVar4.w.j;
            if (i == 0) {
                i2 = C0;
                cybVar = zxbVar.a.d;
                if (cybVar.b != 2) {
                    i3 = cybVar.d1;
                } else {
                    int C02 = lvb.C0(lvb.Fe);
                    i3 = (int) cybVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        cybVar2 = zxbVar.a.d;
                        if (cybVar2.b == 2) {
                            i5 = cybVar2.e1;
                        } else {
                            int C03 = lvb.C0(lvb.Ge);
                            i5 = (int) cybVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                cybVar3 = zxbVar.a.d;
                                if (cybVar3.b != 2) {
                                    i7 = cybVar3.f1;
                                } else {
                                    int C04 = lvb.C0(lvb.He);
                                    i7 = (int) cybVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                cyb cybVar5 = zxbVar.a.d;
                                int i8 = cybVar5.b != 2 ? cybVar5.j1 : cybVar5.w.n;
                                int i9 = cybVar5.m1;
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
                                        yl7 yl7Var2 = this.S;
                                        if (yl7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            yl7Var2.p(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            yl7 yl7Var3 = new yl7(false, i2, i4, i6, i11);
                                            this.S = yl7Var3;
                                            yl7Var3.U = pl.M(6.0f);
                                            yl7Var3.h();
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(zxbVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = we0.d(we0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                yl7Var = this.S;
                                if (yl7Var == null) {
                                    yl7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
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
                        cybVar3 = zxbVar.a.d;
                        if (cybVar3.b != 2) {
                        }
                        cyb cybVar52 = zxbVar.a.d;
                        if (cybVar52.b != 2) {
                        }
                        int i92 = cybVar52.m1;
                        if (i4 != 0) {
                        }
                        yl7Var = this.S;
                        if (yl7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                cybVar2 = zxbVar.a.d;
                if (cybVar2.b == 2) {
                }
                i6 = i5;
                cybVar3 = zxbVar.a.d;
                if (cybVar3.b != 2) {
                }
                cyb cybVar522 = zxbVar.a.d;
                if (cybVar522.b != 2) {
                }
                int i922 = cybVar522.m1;
                if (i4 != 0) {
                }
                yl7Var = this.S;
                if (yl7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        cybVar = zxbVar.a.d;
        if (cybVar.b != 2) {
        }
        i4 = i3;
        cybVar2 = zxbVar.a.d;
        if (cybVar2.b == 2) {
        }
        i6 = i5;
        cybVar3 = zxbVar.a.d;
        if (cybVar3.b != 2) {
        }
        cyb cybVar5222 = zxbVar.a.d;
        if (cybVar5222.b != 2) {
        }
        int i9222 = cybVar5222.m1;
        if (i4 != 0) {
        }
        yl7Var = this.S;
        if (yl7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pl.M(100.0f), pl.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        a88 a88Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            a88Var = this;
            a88Var.h(1, 0L, lr5.c(ze4.x(tL_wallPaper.document.thumbs, pl.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            a88Var = this;
            a88Var.setImageDrawable(null);
        }
        a88Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = ze4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ze4.H(i);
            L = ze4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof at6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            at6 at6Var = (at6) obj;
            TLRPC.Photo photo = at6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = ze4.x(photo.sizes, this.V, true, null, false);
                ze4.H(i);
                L = ze4.L(x, null, true, true);
                str = ze4.s(null, x);
            } else {
                L = kr5.w(at6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            os3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        os3.q(i).a(str, null, this);
        ze4.H(i).U(str);
        Float s2 = kr5.z().s(str);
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

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
