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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m78 extends wf0 implements js3 {
    public RectF K;
    public RadialProgress2 L;
    public mbd M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public vk7 V;
    public int W;
    public je8 a0;
    public int b0;

    @Override // js3
    public final void G(boolean z) {
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if (!(mbdVar2 == null && mbdVar == null) && (mbdVar == null || mbdVar2 == null || mbdVar2.id != mbdVar.id)) {
            return;
        }
        if (z) {
            this.L.setIcon(4, false, true);
        } else {
            v(mbdVar2, true, z);
        }
    }

    @Override // js3
    public final void S(String str) {
        this.L.n(true, 1.0f);
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if (!(mbdVar2 == null && mbdVar == null) && (mbdVar == null || mbdVar2 == null || mbdVar2.id != mbdVar.id)) {
            return;
        }
        v(mbdVar2, false, true);
    }

    @Override // js3
    public int getObserverTag() {
        return this.W;
    }

    @Override // js3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if ((!(mbdVar2 == null && mbdVar == null) && (mbdVar == null || mbdVar2 == null || mbdVar2.id != mbdVar.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(mbdVar2, false, true);
    }

    @Override // wf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    @Override // wf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        kxe kxeVar;
        int i3;
        int i4;
        kxe kxeVar2;
        int i5;
        int i6;
        kxe kxeVar3;
        int i7;
        float f;
        vk7 vk7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        je8 je8Var = this.a0;
        float f2 = ((ixe) je8Var.b).d.q1;
        this.a.O(null);
        ixe ixeVar = (ixe) je8Var.b;
        kxe kxeVar4 = ixeVar.d;
        if (kxeVar4.b == 2) {
            i = kxeVar4.e1;
        } else {
            int C0 = ave.C0(ave.ye);
            i = (int) kxeVar4.w.j;
            if (i == 0) {
                i2 = C0;
                kxeVar = ixeVar.d;
                if (kxeVar.b != 2) {
                    i3 = kxeVar.g1;
                } else {
                    int C02 = ave.C0(ave.ze);
                    i3 = (int) kxeVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        kxeVar2 = ixeVar.d;
                        if (kxeVar2.b == 2) {
                            i5 = kxeVar2.h1;
                        } else {
                            int C03 = ave.C0(ave.Ae);
                            i5 = (int) kxeVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                kxeVar3 = ixeVar.d;
                                if (kxeVar3.b != 2) {
                                    i7 = kxeVar3.i1;
                                } else {
                                    int C04 = ave.C0(ave.Be);
                                    i7 = (int) kxeVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                kxe kxeVar5 = ixeVar.d;
                                int i8 = kxeVar5.b != 2 ? kxeVar5.m1 : kxeVar5.w.n;
                                int i9 = kxeVar5.p1;
                                if (i4 != 0) {
                                    f = 0.0f;
                                    this.O = null;
                                    this.V = null;
                                    this.a.U(null);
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
                                        vk7 vk7Var2 = this.V;
                                        if (vk7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            vk7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            vk7 vk7Var3 = new vk7(false, i2, i4, i6, i11);
                                            this.V = vk7Var3;
                                            vk7Var3.U = pm.M(6.0f);
                                            vk7Var3.i();
                                            this.V.t(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f2 < f) {
                                            imageReceiver.U(this.V.h);
                                        } else {
                                            imageReceiver.U(null);
                                            int i12 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i12 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.O(blendMode);
                                            } else {
                                                imageReceiver2.r1 = new PorterDuffColorFilter(ixeVar.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = qf0.d(qf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.U(null);
                                    }
                                }
                                vk7Var = this.V;
                                if (vk7Var == null) {
                                    vk7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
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
                        kxeVar3 = ixeVar.d;
                        if (kxeVar3.b != 2) {
                        }
                        kxe kxeVar52 = ixeVar.d;
                        if (kxeVar52.b != 2) {
                        }
                        int i92 = kxeVar52.p1;
                        if (i4 != 0) {
                        }
                        vk7Var = this.V;
                        if (vk7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                kxeVar2 = ixeVar.d;
                if (kxeVar2.b == 2) {
                }
                i6 = i5;
                kxeVar3 = ixeVar.d;
                if (kxeVar3.b != 2) {
                }
                kxe kxeVar522 = ixeVar.d;
                if (kxeVar522.b != 2) {
                }
                int i922 = kxeVar522.p1;
                if (i4 != 0) {
                }
                vk7Var = this.V;
                if (vk7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        kxeVar = ixeVar.d;
        if (kxeVar.b != 2) {
        }
        i4 = i3;
        kxeVar2 = ixeVar.d;
        if (kxeVar2.b == 2) {
        }
        i6 = i5;
        kxeVar3 = ixeVar.d;
        if (kxeVar3.b != 2) {
        }
        kxe kxeVar5222 = ixeVar.d;
        if (kxeVar5222.b != 2) {
        }
        int i9222 = kxeVar5222.p1;
        if (i4 != 0) {
        }
        vk7Var = this.V;
        if (vk7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(100.0f), pm.M(100.0f));
    }

    public void setPattern(mbd mbdVar) {
        m78 m78Var;
        this.M = mbdVar;
        if (mbdVar != null) {
            m78Var = this;
            m78Var.h(1, 0L, tq5.d(le4.y(mbdVar.document.thumbs, pm.M(100.0f), false, null, false), mbdVar.document), null, mbdVar, "100_100", null, "png");
        } else {
            m78Var = this;
            m78Var.setImageDrawable(null);
        }
        m78Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof mbd) {
            mbd mbdVar = (mbd) obj;
            String t = le4.t(null, mbdVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            le4.I(i);
            M = le4.M(mbdVar.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof hs6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            hs6 hs6Var = (hs6) obj;
            TLRPC.Photo photo = hs6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = le4.y(photo.sizes, this.b0, true, null, false);
                le4.I(i);
                M = le4.M(y, null, true, true);
                str = le4.t(null, y);
            } else {
                M = sq5.w(hs6Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            ls3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ls3.q(i).a(str, null, this);
        le4.I(i).V(str);
        Float s = sq5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        mbd mbdVar = ((ixe) this.a0.b).d.b1;
        mbd mbdVar2 = this.M;
        if (!(mbdVar2 == null && mbdVar == null) && (mbdVar == null || mbdVar2 == null || mbdVar2.id != mbdVar.id)) {
            this.L.setIcon(4, false, z);
        } else {
            v(mbdVar, false, z);
        }
        super.invalidate();
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
