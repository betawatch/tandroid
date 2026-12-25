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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nh8 extends yg0 implements ex3 {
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
    public pu7 V;
    public int W;
    public v9c a0;
    public int b0;

    @Override // ex3
    public final void G(boolean z) {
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

    @Override // ex3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.a0.a.d.b1;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.M;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // ex3
    public int getObserverTag() {
        return this.W;
    }

    @Override // ex3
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

    @Override // yg0, android.view.View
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
    @Override // yg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        y9c y9cVar;
        int i3;
        int i4;
        y9c y9cVar2;
        int i5;
        int i6;
        y9c y9cVar3;
        int i7;
        float f;
        pu7 pu7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        v9c v9cVar = this.a0;
        float f2 = v9cVar.a.d.q1;
        this.a.O(null);
        y9c y9cVar4 = v9cVar.a.d;
        if (y9cVar4.b == 2) {
            i = y9cVar4.e1;
        } else {
            int C0 = d7c.C0(d7c.ye);
            i = (int) y9cVar4.w.j;
            if (i == 0) {
                i2 = C0;
                y9cVar = v9cVar.a.d;
                if (y9cVar.b != 2) {
                    i3 = y9cVar.g1;
                } else {
                    int C02 = d7c.C0(d7c.ze);
                    i3 = (int) y9cVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        y9cVar2 = v9cVar.a.d;
                        if (y9cVar2.b == 2) {
                            i5 = y9cVar2.h1;
                        } else {
                            int C03 = d7c.C0(d7c.Ae);
                            i5 = (int) y9cVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                y9cVar3 = v9cVar.a.d;
                                if (y9cVar3.b != 2) {
                                    i7 = y9cVar3.i1;
                                } else {
                                    int C04 = d7c.C0(d7c.Be);
                                    i7 = (int) y9cVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                y9c y9cVar5 = v9cVar.a.d;
                                int i8 = y9cVar5.b != 2 ? y9cVar5.m1 : y9cVar5.w.n;
                                int i9 = y9cVar5.p1;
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
                                        pu7 pu7Var2 = this.V;
                                        if (pu7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            pu7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            pu7 pu7Var3 = new pu7(false, i2, i4, i6, i11);
                                            this.V = pu7Var3;
                                            pu7Var3.U = cn.M(6.0f);
                                            pu7Var3.i();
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
                                                imageReceiver2.r1 = new PorterDuffColorFilter(v9cVar.a.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = sg0.d(sg0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.V(null);
                                    }
                                }
                                pu7Var = this.V;
                                if (pu7Var == null) {
                                    pu7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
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
                        y9cVar3 = v9cVar.a.d;
                        if (y9cVar3.b != 2) {
                        }
                        y9c y9cVar52 = v9cVar.a.d;
                        if (y9cVar52.b != 2) {
                        }
                        int i92 = y9cVar52.p1;
                        if (i4 != 0) {
                        }
                        pu7Var = this.V;
                        if (pu7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                y9cVar2 = v9cVar.a.d;
                if (y9cVar2.b == 2) {
                }
                i6 = i5;
                y9cVar3 = v9cVar.a.d;
                if (y9cVar3.b != 2) {
                }
                y9c y9cVar522 = v9cVar.a.d;
                if (y9cVar522.b != 2) {
                }
                int i922 = y9cVar522.p1;
                if (i4 != 0) {
                }
                pu7Var = this.V;
                if (pu7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        y9cVar = v9cVar.a.d;
        if (y9cVar.b != 2) {
        }
        i4 = i3;
        y9cVar2 = v9cVar.a.d;
        if (y9cVar2.b == 2) {
        }
        i6 = i5;
        y9cVar3 = v9cVar.a.d;
        if (y9cVar3.b != 2) {
        }
        y9c y9cVar5222 = v9cVar.a.d;
        if (y9cVar5222.b != 2) {
        }
        int i9222 = y9cVar5222.p1;
        if (i4 != 0) {
        }
        pu7Var = this.V;
        if (pu7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(100.0f), cn.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        nh8 nh8Var;
        this.M = tL_wallPaper;
        if (tL_wallPaper != null) {
            nh8Var = this;
            nh8Var.h(1, 0L, tz5.c(mk4.y(tL_wallPaper.document.thumbs, cn.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            nh8Var = this;
            nh8Var.setImageDrawable(null);
        }
        nh8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = mk4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            mk4.I(i);
            M = mk4.M(tL_wallPaper.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof p17)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            p17 p17Var = (p17) obj;
            TLRPC.Photo photo = p17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = mk4.y(photo.sizes, this.b0, true, null, false);
                mk4.I(i);
                M = mk4.M(y, null, true, true);
                str = mk4.t(null, y);
            } else {
                M = sz5.w(p17Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            gx3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        gx3.q(i).a(str, null, this);
        mk4.I(i).V(str);
        Float s = sz5.z().s(str);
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

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
