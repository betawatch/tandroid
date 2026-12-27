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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ih8 extends vg0 implements zw3 {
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
    public lu7 V;
    public int W;
    public xsd a0;
    public int b0;

    @Override // zw3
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

    @Override // zw3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // zw3
    public int getObserverTag() {
        return this.W;
    }

    @Override // zw3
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
        atd atdVar;
        int i3;
        int i4;
        atd atdVar2;
        int i5;
        int i6;
        atd atdVar3;
        int i7;
        float f;
        lu7 lu7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        xsd xsdVar = this.a0;
        float f2 = xsdVar.a.d.q1;
        this.a.O(null);
        atd atdVar4 = xsdVar.a.d;
        if (atdVar4.b == 2) {
            i = atdVar4.e1;
        } else {
            int C0 = fqd.C0(fqd.ye);
            i = (int) atdVar4.w.j;
            if (i == 0) {
                i2 = C0;
                atdVar = xsdVar.a.d;
                if (atdVar.b != 2) {
                    i3 = atdVar.g1;
                } else {
                    int C02 = fqd.C0(fqd.ze);
                    i3 = (int) atdVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        atdVar2 = xsdVar.a.d;
                        if (atdVar2.b == 2) {
                            i5 = atdVar2.h1;
                        } else {
                            int C03 = fqd.C0(fqd.Ae);
                            i5 = (int) atdVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                atdVar3 = xsdVar.a.d;
                                if (atdVar3.b != 2) {
                                    i7 = atdVar3.i1;
                                } else {
                                    int C04 = fqd.C0(fqd.Be);
                                    i7 = (int) atdVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                atd atdVar5 = xsdVar.a.d;
                                int i8 = atdVar5.b != 2 ? atdVar5.m1 : atdVar5.w.n;
                                int i9 = atdVar5.p1;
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
                                        lu7 lu7Var2 = this.V;
                                        if (lu7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            lu7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            lu7 lu7Var3 = new lu7(false, i2, i4, i6, i11);
                                            this.V = lu7Var3;
                                            lu7Var3.U = an.M(6.0f);
                                            lu7Var3.i();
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
                                                imageReceiver2.r1 = new PorterDuffColorFilter(xsdVar.a.d.o1, PorterDuff.Mode.SRC_IN);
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
                                lu7Var = this.V;
                                if (lu7Var == null) {
                                    lu7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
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
                        atdVar3 = xsdVar.a.d;
                        if (atdVar3.b != 2) {
                        }
                        atd atdVar52 = xsdVar.a.d;
                        if (atdVar52.b != 2) {
                        }
                        int i92 = atdVar52.p1;
                        if (i4 != 0) {
                        }
                        lu7Var = this.V;
                        if (lu7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                atdVar2 = xsdVar.a.d;
                if (atdVar2.b == 2) {
                }
                i6 = i5;
                atdVar3 = xsdVar.a.d;
                if (atdVar3.b != 2) {
                }
                atd atdVar522 = xsdVar.a.d;
                if (atdVar522.b != 2) {
                }
                int i922 = atdVar522.p1;
                if (i4 != 0) {
                }
                lu7Var = this.V;
                if (lu7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        atdVar = xsdVar.a.d;
        if (atdVar.b != 2) {
        }
        i4 = i3;
        atdVar2 = xsdVar.a.d;
        if (atdVar2.b == 2) {
        }
        i6 = i5;
        atdVar3 = xsdVar.a.d;
        if (atdVar3.b != 2) {
        }
        atd atdVar5222 = xsdVar.a.d;
        if (atdVar5222.b != 2) {
        }
        int i9222 = atdVar5222.p1;
        if (i4 != 0) {
        }
        lu7Var = this.V;
        if (lu7Var == null) {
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
        ih8 ih8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            ih8Var = this;
            ih8Var.h(1, 0L, mz5.c(gk4.y(tL_wallPaper.document.thumbs, an.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            ih8Var = this;
            ih8Var.setImageDrawable(null);
        }
        ih8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = gk4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            gk4.I(i);
            M = gk4.M(tL_wallPaper.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof j17)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            j17 j17Var = (j17) obj;
            TLRPC.Photo photo = j17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = gk4.y(photo.sizes, this.b0, true, null, false);
                gk4.I(i);
                M = gk4.M(y, null, true, true);
                str = gk4.t(null, y);
            } else {
                M = lz5.w(j17Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            bx3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        bx3.q(i).a(str, null, this);
        gk4.I(i).V(str);
        Float s = lz5.z().s(str);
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

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
