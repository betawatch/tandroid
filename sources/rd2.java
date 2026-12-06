// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rd2 {
    public final qd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public rd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        qd2 qd2Var = this.a;
        qd2Var.A0(0);
        if (this.b) {
            boolean z2 = this.d;
            if (this.c) {
                boolean z3 = (z2 ? 1 : 0) | 2;
                i = (z2 ? 1 : 0) + 1;
                z = z3;
            } else {
                i = z2 ? 1 : 0;
                z = z2;
            }
            boolean z4 = z;
            if (this.e) {
                i++;
                z4 = (z ? 1 : 0) | 4;
            }
            if (i == 0) {
                this.g = null;
                this.f = 0;
                return;
            }
            qd2Var.u0 = ul.M(60.0f) + qd2Var.u0;
            if (z4 != this.f) {
                this.f = 0;
                int E = er8.E(75.0f, qd2Var.d7, i);
                float O = (qd2Var.d7 - ul.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(qd2.w0(5, fg6.M0(2131743150, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(qd2.w0(30, fg6.M0(2131745090, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(qd2.w0(31, fg6.M0(2131745091, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        z51 z51Var;
        qd2 qd2Var = this.a;
        Drawable[] drawableArr = qd2Var.I2;
        am amVar = qd2Var.T0;
        ai9 ai9Var = qd2Var.s8;
        if (ai9Var == null) {
            ai9Var = new ai9(qd2Var);
            qd2Var.s8 = ai9Var;
        }
        int a = ai9Var.a(qd2Var.S5, qd2Var.ya, qd2Var.za, qd2Var.fc, 4);
        if (qd2Var.Va == null) {
            qd2Var.Va = new z51(qd2Var, 2.0f, 2.0f);
        }
        int M = (int) (amVar.L0 - ul.M(13.0f));
        int M2 = qd2Var.g7 - ul.M(62.0f);
        xb9 xb9Var = qd2Var.N;
        if (!xb9Var.p) {
            M2 -= xb9Var.n;
        }
        if (qd2Var.z7) {
            M2 -= ul.M(qd2Var.G3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (qd2Var.u2 == null) {
            qd2Var.u2 = new RectF();
        }
        float backgroundDrawableRight = (qd2Var.getBackgroundDrawableRight() - (ul.M(10.0f) + ((!qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? 0 : ul.M(6.0f)))) - qd2Var.getExtraTextX();
        xd2 xd2Var = qd2Var.xb;
        if (xd2Var.x0) {
            backgroundDrawableRight += xd2Var.i0;
        }
        qd2Var.u2.set(M, amVar.M0 - ul.M(9.0f), backgroundDrawableRight, ul.M(38.0f) + i);
        float a2 = qd2Var.Va.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, qd2Var.u2.centerX(), qd2Var.u2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            qd2Var.K2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (amVar.M0 - ul.M(9.0f)), (int) backgroundDrawableRight, ul.M(38.0f) + i);
            if (qd2Var.H2 != svb.r1(0.1f, qd2Var.s8.h())) {
                Drawable drawable2 = drawableArr[0];
                int r1 = svb.r1(0.1f, qd2Var.s8.h());
                qd2Var.H2 = r1;
                svb.H1(drawable2, r1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(fma.T0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        qd2Var.s8.c(floor, floor, floor, 1.0f, canvas, qd2Var.u2);
        qd2Var.s8.f(canvas, qd2Var.u2, 1.0f);
        svb.R2.setColor(a);
        svb.S2.setColor(svb.w0(svb.Xd, qd2Var.fc));
        if (qd2Var.S5.P3()) {
            svb.S2.setColor(svb.w0(svb.Wc, qd2Var.fc));
        } else {
            svb.S2.setColor(svb.w0(svb.Vc, qd2Var.fc));
        }
        if (qd2Var.n2 != null) {
            canvas.save();
            canvas.translate(amVar.L0 + amVar.N0 + ul.M(9.0f), ul.M(27.0f) + qd2Var.jb);
            qd2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (qd2Var.g3 != null) {
            canvas.save();
            canvas.translate(amVar.L0 + amVar.N0 + ul.M(9.0f), ul.M(50.0f) + qd2Var.jb);
            qd2Var.g3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            svb.M2.setColor(a);
            svb.Y1.setColor(svb.r1(0.1f, a));
            int alpha = svb.M2.getAlpha();
            svb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(qd2Var.u2.left + ul.M(10.0f), ul.M(f) + i, qd2Var.u2.right - ul.M(7.0f), Math.max(1, ul.M(0.66f)) + ul.M(f) + i, svb.M2);
            svb.M2.setAlpha(alpha);
            int M3 = ul.M(f) + i;
            float M4 = ul.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = qd2Var.s8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                md2 md2Var = (md2) this.g.get(i4);
                float f4 = md2Var.b;
                RectF rectF = md2Var.e;
                float min = Math.min(f4 + M4, qd2Var.u2.right);
                rectF.set(M4, M3, min, ul.M(36.0f) + M3);
                if (z4 && md2Var.g == null) {
                    qd2Var.gb = i3;
                    z = false;
                    kg0 a0 = svb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    md2Var.g = a0;
                    a0.setCallback(qd2Var);
                } else {
                    z = false;
                }
                kg0 kg0Var = md2Var.g;
                float f5 = f3;
                if (kg0Var != null) {
                    kg0Var.setBounds((int) M4, M3, (int) min, ul.M(36.0f) + M3);
                    md2Var.g.draw(canvas);
                }
                if (z3 || (z51Var = md2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = z51Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (md2Var.d != null) {
                    canvas.save();
                    canvas.translate(md2Var.c + M4, ul.M(10.5f) + M3);
                    md2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += md2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
