// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qd2 {
    public final pd2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public qd2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        pd2 pd2Var = this.a;
        pd2Var.C0(0);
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
            pd2Var.y0 = nm.M(60.0f) + pd2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = nu8.E(75.0f, pd2Var.j7, i);
                float O = (pd2Var.j7 - nm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(pd2.y0(5, fj6.M0(2131742967, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(pd2.y0(30, fj6.M0(2131744940, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(pd2.y0(31, fj6.M0(2131744941, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        m61 m61Var;
        pd2 pd2Var = this.a;
        Drawable[] drawableArr = pd2Var.M2;
        dd2 dd2Var = pd2Var.X0;
        al9 al9Var = pd2Var.y8;
        if (al9Var == null) {
            al9Var = new al9(pd2Var);
            pd2Var.y8 = al9Var;
        }
        int a = al9Var.a(pd2Var.W5, pd2Var.Va, pd2Var.Wa, pd2Var.Dc, 4);
        if (pd2Var.sb == null) {
            pd2Var.sb = new m61(pd2Var, 2.0f, 2.0f);
        }
        int M = (int) (dd2Var.O0 - nm.M(13.0f));
        int M2 = pd2Var.m7 - nm.M(62.0f);
        bf9 bf9Var = pd2Var.R;
        if (!bf9Var.p) {
            M2 -= bf9Var.n;
        }
        if (pd2Var.F7) {
            M2 -= nm.M(pd2Var.c4() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (pd2Var.y2 == null) {
            pd2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (pd2Var.getBackgroundDrawableRight() - (nm.M(10.0f) + ((!pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? 0 : nm.M(6.0f)))) - pd2Var.getExtraTextX();
        wd2 wd2Var = pd2Var.Vb;
        if (wd2Var.x0) {
            backgroundDrawableRight += wd2Var.i0;
        }
        pd2Var.y2.set(M, dd2Var.P0 - nm.M(9.0f), backgroundDrawableRight, nm.M(38.0f) + i);
        float a2 = pd2Var.sb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, pd2Var.y2.centerX(), pd2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            pd2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (dd2Var.P0 - nm.M(9.0f)), (int) backgroundDrawableRight, nm.M(38.0f) + i);
            if (pd2Var.L2 != yle.q1(0.1f, pd2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = yle.q1(0.1f, pd2Var.y8.h());
                pd2Var.L2 = q1;
                yle.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(apa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        pd2Var.y8.c(floor, floor, floor, 1.0f, canvas, pd2Var.y2);
        pd2Var.y8.f(canvas, pd2Var.y2, 1.0f);
        yle.L2.setColor(a);
        yle.M2.setColor(yle.u0(yle.Rd, pd2Var.Dc));
        if (pd2Var.W5.c4()) {
            yle.M2.setColor(yle.u0(yle.Qc, pd2Var.Dc));
        } else {
            yle.M2.setColor(yle.u0(yle.Pc, pd2Var.Dc));
        }
        if (pd2Var.r2 != null) {
            canvas.save();
            canvas.translate(dd2Var.O0 + dd2Var.Q0 + nm.M(9.0f), nm.M(27.0f) + pd2Var.Gb);
            pd2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (pd2Var.k3 != null) {
            canvas.save();
            canvas.translate(dd2Var.O0 + dd2Var.Q0 + nm.M(9.0f), nm.M(50.0f) + pd2Var.Gb);
            pd2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            yle.G2.setColor(a);
            yle.W1.setColor(yle.q1(0.1f, a));
            int alpha = yle.G2.getAlpha();
            yle.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(pd2Var.y2.left + nm.M(10.0f), nm.M(f) + i, pd2Var.y2.right - nm.M(7.0f), Math.max(1, nm.M(0.66f)) + nm.M(f) + i, yle.G2);
            yle.G2.setAlpha(alpha);
            int M3 = nm.M(f) + i;
            float M4 = nm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = pd2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                kd2 kd2Var = (kd2) this.g.get(i4);
                float f4 = kd2Var.b;
                RectF rectF = kd2Var.e;
                float min = Math.min(f4 + M4, pd2Var.y2.right);
                rectF.set(M4, M3, min, nm.M(36.0f) + M3);
                if (z4 && kd2Var.g == null) {
                    pd2Var.Db = i3;
                    z = false;
                    qw9 Y = yle.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    kd2Var.g = Y;
                    Y.setCallback(pd2Var);
                } else {
                    z = false;
                }
                qw9 qw9Var = kd2Var.g;
                float f5 = f3;
                if (qw9Var != null) {
                    qw9Var.setBounds((int) M4, M3, (int) min, nm.M(36.0f) + M3);
                    kd2Var.g.draw(canvas);
                }
                if (z3 || (m61Var = kd2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = m61Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (kd2Var.d != null) {
                    canvas.save();
                    canvas.translate(kd2Var.c + M4, nm.M(10.5f) + M3);
                    kd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += kd2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
