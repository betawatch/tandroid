// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fc2 {
    public final ec2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public fc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        ec2 ec2Var = this.a;
        ec2Var.B0(0);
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
            ec2Var.v0 = gl.M(60.0f) + ec2Var.v0;
            if (z4 != this.f) {
                this.f = 0;
                int D = km8.D(75.0f, ec2Var.b7, i);
                float O = (ec2Var.b7 - gl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(ec2.x0(5, sc6.M0(2131743200, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(ec2.x0(30, sc6.M0(2131745137, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(ec2.x0(31, sc6.M0(2131745138, "SharedContactAdd"), D, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        w41 w41Var;
        ec2 ec2Var = this.a;
        Drawable[] drawableArr = ec2Var.J2;
        ml mlVar = ec2Var.U0;
        id9 id9Var = ec2Var.q8;
        if (id9Var == null) {
            id9Var = new id9(ec2Var);
            ec2Var.q8 = id9Var;
        }
        int a = id9Var.a(ec2Var.Q5, ec2Var.wa, ec2Var.xa, ec2Var.dc, 4);
        if (ec2Var.Ta == null) {
            ec2Var.Ta = new w41(ec2Var, 2.0f, 2.0f);
        }
        int M = (int) (mlVar.L0 - gl.M(13.0f));
        int M2 = ec2Var.e7 - gl.M(62.0f);
        f79 f79Var = ec2Var.O;
        if (!f79Var.p) {
            M2 -= f79Var.n;
        }
        if (ec2Var.x7) {
            M2 -= gl.M(ec2Var.I3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (ec2Var.v2 == null) {
            ec2Var.v2 = new RectF();
        }
        float backgroundDrawableRight = (ec2Var.getBackgroundDrawableRight() - (gl.M(10.0f) + ((!ec2Var.Q5.O3() || ec2Var.C6 || ec2Var.K) ? 0 : gl.M(6.0f)))) - ec2Var.getExtraTextX();
        lc2 lc2Var = ec2Var.vb;
        if (lc2Var.x0) {
            backgroundDrawableRight += lc2Var.i0;
        }
        ec2Var.v2.set(M, mlVar.M0 - gl.M(9.0f), backgroundDrawableRight, gl.M(38.0f) + i);
        float a2 = ec2Var.Ta.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, ec2Var.v2.centerX(), ec2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            ec2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (mlVar.M0 - gl.M(9.0f)), (int) backgroundDrawableRight, gl.M(38.0f) + i);
            if (ec2Var.I2 != pqb.p1(0.1f, ec2Var.q8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = pqb.p1(0.1f, ec2Var.q8.h());
                ec2Var.I2 = p1;
                pqb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(kha.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        ec2Var.q8.c(floor, floor, floor, 1.0f, canvas, ec2Var.v2);
        ec2Var.q8.f(canvas, ec2Var.v2, 1.0f);
        pqb.R2.setColor(a);
        pqb.S2.setColor(pqb.v0(pqb.Xd, ec2Var.dc));
        if (ec2Var.Q5.O3()) {
            pqb.S2.setColor(pqb.v0(pqb.Wc, ec2Var.dc));
        } else {
            pqb.S2.setColor(pqb.v0(pqb.Vc, ec2Var.dc));
        }
        if (ec2Var.o2 != null) {
            canvas.save();
            canvas.translate(mlVar.L0 + mlVar.N0 + gl.M(9.0f), gl.M(27.0f) + ec2Var.hb);
            zra.g(canvas, ec2Var.o2);
            canvas.restore();
        }
        if (ec2Var.e3 != null) {
            canvas.save();
            canvas.translate(mlVar.L0 + mlVar.N0 + gl.M(9.0f), gl.M(50.0f) + ec2Var.hb);
            zra.g(canvas, ec2Var.e3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            pqb.M2.setColor(a);
            pqb.Y1.setColor(pqb.p1(0.1f, a));
            int alpha = pqb.M2.getAlpha();
            pqb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(ec2Var.v2.left + gl.M(10.0f), gl.M(f) + i, ec2Var.v2.right - gl.M(7.0f), Math.max(1, gl.M(0.66f)) + gl.M(f) + i, pqb.M2);
            pqb.M2.setAlpha(alpha);
            int M3 = gl.M(f) + i;
            float M4 = gl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = ec2Var.q8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                ac2 ac2Var = (ac2) this.g.get(i4);
                float f4 = ac2Var.b;
                RectF rectF = ac2Var.e;
                float min = Math.min(f4 + M4, ec2Var.v2.right);
                rectF.set(M4, M3, min, gl.M(36.0f) + M3);
                if (z4 && ac2Var.g == null) {
                    ec2Var.eb = i3;
                    z = false;
                    hf0 a0 = pqb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    ac2Var.g = a0;
                    a0.setCallback(ec2Var);
                } else {
                    z = false;
                }
                hf0 hf0Var = ac2Var.g;
                float f5 = f3;
                if (hf0Var != null) {
                    hf0Var.setBounds((int) M4, M3, (int) min, gl.M(36.0f) + M3);
                    ac2Var.g.draw(canvas);
                }
                if (z3 || (w41Var = ac2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = w41Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (ac2Var.d != null) {
                    canvas.save();
                    canvas.translate(ac2Var.c + M4, gl.M(10.5f) + M3);
                    ac2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += ac2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
