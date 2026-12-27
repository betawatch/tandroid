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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ii8 extends vg0 implements ax3 {
    public RectF K;
    public RadialProgress2 L;
    public TLRPC.TL_wallPaper M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public zu7 V;
    public int W;
    public gud a0;
    public int b0;

    @Override // ax3
    public final void F(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        if (z) {
            this.L.setIcon(4, false, true);
        } else {
            v(tL_wallPaper2, true, z);
        }
    }

    @Override // ax3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // ax3
    public int getObserverTag() {
        return this.W;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // vg0, android.view.View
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
    @Override // vg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        jud judVar;
        int i3;
        int i4;
        jud judVar2;
        int i5;
        int i6;
        jud judVar3;
        int i7;
        float f;
        zu7 zu7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        gud gudVar = this.a0;
        float f2 = gudVar.a.d.q1;
        this.a.O(null);
        jud judVar4 = gudVar.a.d;
        if (judVar4.b == 2) {
            i = judVar4.e1;
        } else {
            int C0 = ord.C0(ord.ye);
            i = (int) judVar4.w.j;
            if (i == 0) {
                i2 = C0;
                judVar = gudVar.a.d;
                if (judVar.b != 2) {
                    i3 = judVar.g1;
                } else {
                    int C02 = ord.C0(ord.ze);
                    i3 = (int) judVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        judVar2 = gudVar.a.d;
                        if (judVar2.b == 2) {
                            i5 = judVar2.h1;
                        } else {
                            int C03 = ord.C0(ord.Ae);
                            i5 = (int) judVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                judVar3 = gudVar.a.d;
                                if (judVar3.b != 2) {
                                    i7 = judVar3.i1;
                                } else {
                                    int C04 = ord.C0(ord.Be);
                                    i7 = (int) judVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                jud judVar5 = gudVar.a.d;
                                int i8 = judVar5.b != 2 ? judVar5.m1 : judVar5.w.n;
                                int i9 = judVar5.p1;
                                if (i4 != 0) {
                                    f = 0.0f;
                                    this.O = null;
                                    this.V = null;
                                    this.a.V(null);
                                } else if (this.O != null && i2 == this.P && i4 == this.Q && i6 == this.R && i7 == this.S && i8 == this.T) {
                                    f = 0.0f;
                                } else {
                                    this.P = i2;
                                    this.Q = i4;
                                    this.R = i6;
                                    this.S = i7;
                                    this.T = i8;
                                    if (i6 != 0) {
                                        this.O = null;
                                        zu7 zu7Var2 = this.V;
                                        if (zu7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            zu7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            zu7 zu7Var3 = new zu7(false, i2, i4, i6, i11);
                                            this.V = zu7Var3;
                                            zu7Var3.U = an.M(6.0f);
                                            zu7Var3.i();
                                            this.V.t(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f2 < f) {
                                            imageReceiver.V(this.V.h);
                                        } else {
                                            imageReceiver.V(null);
                                            int i12 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i12 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.O(blendMode);
                                            } else {
                                                imageReceiver2.r1 = new PorterDuffColorFilter(gudVar.a.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = pg0.d(pg0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.V(null);
                                    }
                                }
                                zu7Var = this.V;
                                if (zu7Var == null) {
                                    zu7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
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
                        judVar3 = gudVar.a.d;
                        if (judVar3.b != 2) {
                        }
                        jud judVar52 = gudVar.a.d;
                        if (judVar52.b != 2) {
                        }
                        int i92 = judVar52.p1;
                        if (i4 != 0) {
                        }
                        zu7Var = this.V;
                        if (zu7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                judVar2 = gudVar.a.d;
                if (judVar2.b == 2) {
                }
                i6 = i5;
                judVar3 = gudVar.a.d;
                if (judVar3.b != 2) {
                }
                jud judVar522 = gudVar.a.d;
                if (judVar522.b != 2) {
                }
                int i922 = judVar522.p1;
                if (i4 != 0) {
                }
                zu7Var = this.V;
                if (zu7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        judVar = gudVar.a.d;
        if (judVar.b != 2) {
        }
        i4 = i3;
        judVar2 = gudVar.a.d;
        if (judVar2.b == 2) {
        }
        i6 = i5;
        judVar3 = gudVar.a.d;
        if (judVar3.b != 2) {
        }
        jud judVar5222 = gudVar.a.d;
        if (judVar5222.b != 2) {
        }
        int i9222 = judVar5222.p1;
        if (i4 != 0) {
        }
        zu7Var = this.V;
        if (zu7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(an.M(100.0f), an.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        ii8 ii8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            ii8Var = this;
            ii8Var.h(1, 0L, oz5.c(hk4.y(tL_wallPaper.document.thumbs, an.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            ii8Var = this;
            ii8Var.setImageDrawable(null);
        }
        ii8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = hk4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            hk4.I(i);
            M = hk4.M(tL_wallPaper.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof x17)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            x17 x17Var = (x17) obj;
            TLRPC.Photo photo = x17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = hk4.y(photo.sizes, this.b0, true, null, false);
                hk4.I(i);
                M = hk4.M(y, null, true, true);
                str = hk4.t(null, y);
            } else {
                M = nz5.w(x17Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            cx3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        cx3.q(i).a(str, null, this);
        hk4.I(i).V(str);
        Float s = nz5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            this.L.setIcon(4, false, z);
        } else {
            v(tL_wallPaper, false, z);
        }
        super.invalidate();
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
