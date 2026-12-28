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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ka8 extends cg0 implements yt3 {
    public RectF K;
    public RadialProgress2 L;
    public w1d M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public wn7 V;
    public int W;
    public q19 a0;
    public int b0;

    @Override // yt3
    public final void H(boolean z) {
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if (!(w1dVar2 == null && w1dVar == null) && (w1dVar == null || w1dVar2 == null || w1dVar2.id != w1dVar.id)) {
            return;
        }
        if (z) {
            this.L.setIcon(4, false, true);
        } else {
            v(w1dVar2, true, z);
        }
    }

    @Override // yt3
    public final void T(String str) {
        this.L.n(true, 1.0f);
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if (!(w1dVar2 == null && w1dVar == null) && (w1dVar == null || w1dVar2 == null || w1dVar2.id != w1dVar.id)) {
            return;
        }
        v(w1dVar2, false, true);
    }

    @Override // yt3
    public int getObserverTag() {
        return this.W;
    }

    @Override // yt3
    public final void j(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if ((!(w1dVar2 == null && w1dVar == null) && (w1dVar == null || w1dVar2 == null || w1dVar2.id != w1dVar.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(w1dVar2, false, true);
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
        ple pleVar;
        int i3;
        int i4;
        ple pleVar2;
        int i5;
        int i6;
        ple pleVar3;
        int i7;
        float f;
        wn7 wn7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        q19 q19Var = this.a0;
        float f2 = ((nle) q19Var.b).d.q1;
        this.a.O(null);
        nle nleVar = (nle) q19Var.b;
        ple pleVar4 = nleVar.d;
        if (pleVar4.b == 2) {
            i = pleVar4.e1;
        } else {
            int C0 = aje.C0(aje.ye);
            i = (int) pleVar4.w.j;
            if (i == 0) {
                i2 = C0;
                pleVar = nleVar.d;
                if (pleVar.b != 2) {
                    i3 = pleVar.g1;
                } else {
                    int C02 = aje.C0(aje.ze);
                    i3 = (int) pleVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        pleVar2 = nleVar.d;
                        if (pleVar2.b == 2) {
                            i5 = pleVar2.h1;
                        } else {
                            int C03 = aje.C0(aje.Ae);
                            i5 = (int) pleVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                pleVar3 = nleVar.d;
                                if (pleVar3.b != 2) {
                                    i7 = pleVar3.i1;
                                } else {
                                    int C04 = aje.C0(aje.Be);
                                    i7 = (int) pleVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                ple pleVar5 = nleVar.d;
                                int i8 = pleVar5.b != 2 ? pleVar5.m1 : pleVar5.w.n;
                                int i9 = pleVar5.p1;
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
                                        wn7 wn7Var2 = this.V;
                                        if (wn7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            wn7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            wn7 wn7Var3 = new wn7(false, i2, i4, i6, i11);
                                            this.V = wn7Var3;
                                            wn7Var3.U = nm.M(6.0f);
                                            wn7Var3.i();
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
                                                imageReceiver2.r1 = new PorterDuffColorFilter(nleVar.d.o1, PorterDuff.Mode.SRC_IN);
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
                                wn7Var = this.V;
                                if (wn7Var == null) {
                                    wn7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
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
                        pleVar3 = nleVar.d;
                        if (pleVar3.b != 2) {
                        }
                        ple pleVar52 = nleVar.d;
                        if (pleVar52.b != 2) {
                        }
                        int i92 = pleVar52.p1;
                        if (i4 != 0) {
                        }
                        wn7Var = this.V;
                        if (wn7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                pleVar2 = nleVar.d;
                if (pleVar2.b == 2) {
                }
                i6 = i5;
                pleVar3 = nleVar.d;
                if (pleVar3.b != 2) {
                }
                ple pleVar522 = nleVar.d;
                if (pleVar522.b != 2) {
                }
                int i922 = pleVar522.p1;
                if (i4 != 0) {
                }
                wn7Var = this.V;
                if (wn7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        pleVar = nleVar.d;
        if (pleVar.b != 2) {
        }
        i4 = i3;
        pleVar2 = nleVar.d;
        if (pleVar2.b == 2) {
        }
        i6 = i5;
        pleVar3 = nleVar.d;
        if (pleVar3.b != 2) {
        }
        ple pleVar5222 = nleVar.d;
        if (pleVar5222.b != 2) {
        }
        int i9222 = pleVar5222.p1;
        if (i4 != 0) {
        }
        wn7Var = this.V;
        if (wn7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(100.0f), nm.M(100.0f));
    }

    public void setPattern(w1d w1dVar) {
        ka8 ka8Var;
        this.M = w1dVar;
        if (w1dVar != null) {
            ka8Var = this;
            ka8Var.h(1, 0L, yt5.c(og4.y(w1dVar.document.thumbs, nm.M(100.0f), false, null, false), w1dVar.document), null, w1dVar, "100_100", null, "png");
        } else {
            ka8Var = this;
            ka8Var.setImageDrawable(null);
        }
        ka8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof w1d) {
            w1d w1dVar = (w1d) obj;
            String t = og4.t(null, w1dVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            og4.I(i);
            M = og4.M(w1dVar.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof yu6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            yu6 yu6Var = (yu6) obj;
            TLRPC.Photo photo = yu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = og4.y(photo.sizes, this.b0, true, null, false);
                og4.I(i);
                M = og4.M(y, null, true, true);
                str = og4.t(null, y);
            } else {
                M = xt5.w(yu6Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            au3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        au3.q(i).a(str, null, this);
        og4.I(i).V(str);
        Float s = xt5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        w1d w1dVar = ((nle) this.a0.b).d.b1;
        w1d w1dVar2 = this.M;
        if (!(w1dVar2 == null && w1dVar == null) && (w1dVar == null || w1dVar2 == null || w1dVar2.id != w1dVar.id)) {
            this.L.setIcon(4, false, z);
        } else {
            v(w1dVar, false, z);
        }
        super.invalidate();
    }

    @Override // yt3
    public final void n(long j, long j2) {
    }
}
