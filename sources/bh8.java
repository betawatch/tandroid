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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bh8 extends xf0 implements zv3 {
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
    public rt7 V;
    public int W;
    public c9c a0;
    public int b0;

    @Override // zv3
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

    @Override // zv3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // zv3
    public int getObserverTag() {
        return this.W;
    }

    @Override // zv3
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

    @Override // xf0, android.view.View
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
    @Override // xf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        f9c f9cVar;
        int i3;
        int i4;
        f9c f9cVar2;
        int i5;
        int i6;
        f9c f9cVar3;
        int i7;
        float f;
        rt7 rt7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        c9c c9cVar = this.a0;
        float f2 = c9cVar.a.d.q1;
        this.a.O(null);
        f9c f9cVar4 = c9cVar.a.d;
        if (f9cVar4.b == 2) {
            i = f9cVar4.e1;
        } else {
            int B0 = j6c.B0(j6c.ye);
            i = (int) f9cVar4.w.j;
            if (i == 0) {
                i2 = B0;
                f9cVar = c9cVar.a.d;
                if (f9cVar.b != 2) {
                    i3 = f9cVar.g1;
                } else {
                    int B02 = j6c.B0(j6c.ze);
                    i3 = (int) f9cVar.w.k;
                    if (i3 == 0) {
                        i4 = B02;
                        f9cVar2 = c9cVar.a.d;
                        if (f9cVar2.b == 2) {
                            i5 = f9cVar2.h1;
                        } else {
                            int B03 = j6c.B0(j6c.Ae);
                            i5 = (int) f9cVar2.w.l;
                            if (i5 == 0) {
                                i6 = B03;
                                f9cVar3 = c9cVar.a.d;
                                if (f9cVar3.b != 2) {
                                    i7 = f9cVar3.i1;
                                } else {
                                    int B04 = j6c.B0(j6c.Be);
                                    i7 = (int) f9cVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = B04;
                                    }
                                }
                                f9c f9cVar5 = c9cVar.a.d;
                                int i8 = f9cVar5.b != 2 ? f9cVar5.m1 : f9cVar5.w.n;
                                int i9 = f9cVar5.p1;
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
                                        rt7 rt7Var2 = this.V;
                                        if (rt7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            rt7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            rt7 rt7Var3 = new rt7(false, i2, i4, i6, i11);
                                            this.V = rt7Var3;
                                            rt7Var3.U = cm.M(6.0f);
                                            rt7Var3.i();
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
                                                imageReceiver2.r1 = new PorterDuffColorFilter(c9cVar.a.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = sf0.d(sf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.V(null);
                                    }
                                }
                                rt7Var = this.V;
                                if (rt7Var == null) {
                                    rt7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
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
                        f9cVar3 = c9cVar.a.d;
                        if (f9cVar3.b != 2) {
                        }
                        f9c f9cVar52 = c9cVar.a.d;
                        if (f9cVar52.b != 2) {
                        }
                        int i92 = f9cVar52.p1;
                        if (i4 != 0) {
                        }
                        rt7Var = this.V;
                        if (rt7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                f9cVar2 = c9cVar.a.d;
                if (f9cVar2.b == 2) {
                }
                i6 = i5;
                f9cVar3 = c9cVar.a.d;
                if (f9cVar3.b != 2) {
                }
                f9c f9cVar522 = c9cVar.a.d;
                if (f9cVar522.b != 2) {
                }
                int i922 = f9cVar522.p1;
                if (i4 != 0) {
                }
                rt7Var = this.V;
                if (rt7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        f9cVar = c9cVar.a.d;
        if (f9cVar.b != 2) {
        }
        i4 = i3;
        f9cVar2 = c9cVar.a.d;
        if (f9cVar2.b == 2) {
        }
        i6 = i5;
        f9cVar3 = c9cVar.a.d;
        if (f9cVar3.b != 2) {
        }
        f9c f9cVar5222 = c9cVar.a.d;
        if (f9cVar5222.b != 2) {
        }
        int i9222 = f9cVar5222.p1;
        if (i4 != 0) {
        }
        rt7Var = this.V;
        if (rt7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(100.0f), cm.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        bh8 bh8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            bh8Var = this;
            bh8Var.h(1, 0L, qy5.c(kj4.x(tL_wallPaper.document.thumbs, cm.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            bh8Var = this;
            bh8Var.setImageDrawable(null);
        }
        bh8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = kj4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            kj4.H(i);
            L = kj4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof t07)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            t07 t07Var = (t07) obj;
            TLRPC.Photo photo = t07Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = kj4.x(photo.sizes, this.b0, true, null, false);
                kj4.H(i);
                L = kj4.L(x, null, true, true);
                str = kj4.s(null, x);
            } else {
                L = py5.w(t07Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            bw3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        bw3.q(i).a(str, null, this);
        kj4.H(i).U(str);
        Float s2 = py5.z().s(str);
        if (s2 != null) {
            radialProgress2.n(z2, s2.floatValue());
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

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
