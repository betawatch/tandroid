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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cc8 extends cg0 implements zt3 {
    public RectF K;
    public RadialProgress2 L;
    public q4d M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public bp7 V;
    public int W;
    public h39 a0;
    public int b0;

    @Override // zt3
    public final void H(boolean z) {
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if (!(q4dVar2 == null && q4dVar == null) && (q4dVar == null || q4dVar2 == null || q4dVar2.id != q4dVar.id)) {
            return;
        }
        if (z) {
            this.L.setIcon(4, false, true);
        } else {
            v(q4dVar2, true, z);
        }
    }

    @Override // zt3
    public final void T(String str) {
        this.L.n(true, 1.0f);
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if (!(q4dVar2 == null && q4dVar == null) && (q4dVar == null || q4dVar2 == null || q4dVar2.id != q4dVar.id)) {
            return;
        }
        v(q4dVar2, false, true);
    }

    @Override // zt3
    public int getObserverTag() {
        return this.W;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if ((!(q4dVar2 == null && q4dVar == null) && (q4dVar == null || q4dVar2 == null || q4dVar2.id != q4dVar.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(q4dVar2, false, true);
    }

    @Override // cg0, android.view.View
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
    @Override // cg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        ooe ooeVar;
        int i3;
        int i4;
        ooe ooeVar2;
        int i5;
        int i6;
        ooe ooeVar3;
        int i7;
        float f;
        bp7 bp7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        h39 h39Var = this.a0;
        float f2 = ((moe) h39Var.b).d.q1;
        this.a.O(null);
        moe moeVar = (moe) h39Var.b;
        ooe ooeVar4 = moeVar.d;
        if (ooeVar4.b == 2) {
            i = ooeVar4.e1;
        } else {
            int C0 = yle.C0(yle.ye);
            i = (int) ooeVar4.w.j;
            if (i == 0) {
                i2 = C0;
                ooeVar = moeVar.d;
                if (ooeVar.b != 2) {
                    i3 = ooeVar.g1;
                } else {
                    int C02 = yle.C0(yle.ze);
                    i3 = (int) ooeVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        ooeVar2 = moeVar.d;
                        if (ooeVar2.b == 2) {
                            i5 = ooeVar2.h1;
                        } else {
                            int C03 = yle.C0(yle.Ae);
                            i5 = (int) ooeVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                ooeVar3 = moeVar.d;
                                if (ooeVar3.b != 2) {
                                    i7 = ooeVar3.i1;
                                } else {
                                    int C04 = yle.C0(yle.Be);
                                    i7 = (int) ooeVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                ooe ooeVar5 = moeVar.d;
                                int i8 = ooeVar5.b != 2 ? ooeVar5.m1 : ooeVar5.w.n;
                                int i9 = ooeVar5.p1;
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
                                        bp7 bp7Var2 = this.V;
                                        if (bp7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            bp7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            bp7 bp7Var3 = new bp7(false, i2, i4, i6, i11);
                                            this.V = bp7Var3;
                                            bp7Var3.U = nm.M(6.0f);
                                            bp7Var3.i();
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
                                                imageReceiver2.r1 = new PorterDuffColorFilter(moeVar.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = wf0.d(wf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.U(null);
                                    }
                                }
                                bp7Var = this.V;
                                if (bp7Var == null) {
                                    bp7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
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
                        ooeVar3 = moeVar.d;
                        if (ooeVar3.b != 2) {
                        }
                        ooe ooeVar52 = moeVar.d;
                        if (ooeVar52.b != 2) {
                        }
                        int i92 = ooeVar52.p1;
                        if (i4 != 0) {
                        }
                        bp7Var = this.V;
                        if (bp7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                ooeVar2 = moeVar.d;
                if (ooeVar2.b == 2) {
                }
                i6 = i5;
                ooeVar3 = moeVar.d;
                if (ooeVar3.b != 2) {
                }
                ooe ooeVar522 = moeVar.d;
                if (ooeVar522.b != 2) {
                }
                int i922 = ooeVar522.p1;
                if (i4 != 0) {
                }
                bp7Var = this.V;
                if (bp7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        ooeVar = moeVar.d;
        if (ooeVar.b != 2) {
        }
        i4 = i3;
        ooeVar2 = moeVar.d;
        if (ooeVar2.b == 2) {
        }
        i6 = i5;
        ooeVar3 = moeVar.d;
        if (ooeVar3.b != 2) {
        }
        ooe ooeVar5222 = moeVar.d;
        if (ooeVar5222.b != 2) {
        }
        int i9222 = ooeVar5222.p1;
        if (i4 != 0) {
        }
        bp7Var = this.V;
        if (bp7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(100.0f), nm.M(100.0f));
    }

    public void setPattern(q4d q4dVar) {
        cc8 cc8Var;
        this.M = q4dVar;
        if (q4dVar != null) {
            cc8Var = this;
            cc8Var.h(1, 0L, au5.c(pg4.y(q4dVar.document.thumbs, nm.M(100.0f), false, null, false), q4dVar.document), null, q4dVar, "100_100", null, "png");
        } else {
            cc8Var = this;
            cc8Var.setImageDrawable(null);
        }
        cc8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof q4d) {
            q4d q4dVar = (q4d) obj;
            String t = pg4.t(null, q4dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            pg4.I(i);
            M = pg4.M(q4dVar.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof fw6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            fw6 fw6Var = (fw6) obj;
            TLRPC.Photo photo = fw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = pg4.y(photo.sizes, this.b0, true, null, false);
                pg4.I(i);
                M = pg4.M(y, null, true, true);
                str = pg4.t(null, y);
            } else {
                M = zt5.w(fw6Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            bu3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        bu3.q(i).a(str, null, this);
        pg4.I(i).V(str);
        Float s = zt5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        q4d q4dVar = ((moe) this.a0.b).d.b1;
        q4d q4dVar2 = this.M;
        if (!(q4dVar2 == null && q4dVar == null) && (q4dVar == null || q4dVar2 == null || q4dVar2.id != q4dVar.id)) {
            this.L.setIcon(4, false, z);
        } else {
            v(q4dVar, false, z);
        }
        super.invalidate();
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
