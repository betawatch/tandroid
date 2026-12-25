// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eg2 {
    public final dg2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public eg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        dg2 dg2Var = this.a;
        dg2Var.B0(0);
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
            dg2Var.y0 = cn.M(60.0f) + dg2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = k09.E(75.0f, dg2Var.j7, i);
                float O = (dg2Var.j7 - cn.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(dg2.x0(5, uo6.M0(2131743002, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(dg2.x0(30, uo6.M0(2131744973, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(dg2.x0(31, uo6.M0(2131744974, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        t71 t71Var;
        dg2 dg2Var = this.a;
        Drawable[] drawableArr = dg2Var.M2;
        rf2 rf2Var = dg2Var.X0;
        sr9 sr9Var = dg2Var.y8;
        if (sr9Var == null) {
            sr9Var = new sr9(dg2Var);
            dg2Var.y8 = sr9Var;
        }
        int a = sr9Var.a(dg2Var.W5, dg2Var.Ia, dg2Var.Ja, dg2Var.pc, 4);
        if (dg2Var.fb == null) {
            dg2Var.fb = new t71(dg2Var, 2.0f, 2.0f);
        }
        int M = (int) (rf2Var.O0 - cn.M(13.0f));
        int M2 = dg2Var.m7 - cn.M(62.0f);
        ql9 ql9Var = dg2Var.R;
        if (!ql9Var.p) {
            M2 -= ql9Var.n;
        }
        if (dg2Var.F7) {
            M2 -= cn.M(dg2Var.Y3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (dg2Var.y2 == null) {
            dg2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (dg2Var.getBackgroundDrawableRight() - (cn.M(10.0f) + ((!dg2Var.W5.a4() || dg2Var.I6 || dg2Var.M) ? 0 : cn.M(6.0f)))) - dg2Var.getExtraTextX();
        kg2 kg2Var = dg2Var.Hb;
        if (kg2Var.x0) {
            backgroundDrawableRight += kg2Var.i0;
        }
        dg2Var.y2.set(M, rf2Var.P0 - cn.M(9.0f), backgroundDrawableRight, cn.M(38.0f) + i);
        float a2 = dg2Var.fb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, dg2Var.y2.centerX(), dg2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            dg2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (rf2Var.P0 - cn.M(9.0f)), (int) backgroundDrawableRight, cn.M(38.0f) + i);
            if (dg2Var.L2 != d7c.q1(0.1f, dg2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = d7c.q1(0.1f, dg2Var.y8.h());
                dg2Var.L2 = q1;
                d7c.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(xwa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        dg2Var.y8.c(floor, floor, floor, 1.0f, canvas, dg2Var.y2);
        dg2Var.y8.f(canvas, dg2Var.y2, 1.0f);
        d7c.L2.setColor(a);
        d7c.M2.setColor(d7c.u0(d7c.Rd, dg2Var.pc));
        if (dg2Var.W5.a4()) {
            d7c.M2.setColor(d7c.u0(d7c.Qc, dg2Var.pc));
        } else {
            d7c.M2.setColor(d7c.u0(d7c.Pc, dg2Var.pc));
        }
        if (dg2Var.r2 != null) {
            canvas.save();
            canvas.translate(rf2Var.O0 + rf2Var.Q0 + cn.M(9.0f), cn.M(27.0f) + dg2Var.tb);
            dg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (dg2Var.k3 != null) {
            canvas.save();
            canvas.translate(rf2Var.O0 + rf2Var.Q0 + cn.M(9.0f), cn.M(50.0f) + dg2Var.tb);
            dg2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            d7c.G2.setColor(a);
            d7c.W1.setColor(d7c.q1(0.1f, a));
            int alpha = d7c.G2.getAlpha();
            d7c.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(dg2Var.y2.left + cn.M(10.0f), cn.M(f) + i, dg2Var.y2.right - cn.M(7.0f), Math.max(1, cn.M(0.66f)) + cn.M(f) + i, d7c.G2);
            d7c.G2.setAlpha(alpha);
            int M3 = cn.M(f) + i;
            float M4 = cn.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = dg2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                yf2 yf2Var = (yf2) this.g.get(i4);
                float f4 = yf2Var.b;
                RectF rectF = yf2Var.e;
                float min = Math.min(f4 + M4, dg2Var.y2.right);
                rectF.set(M4, M3, min, cn.M(36.0f) + M3);
                if (z4 && yf2Var.g == null) {
                    dg2Var.qb = i3;
                    z = false;
                    k3a Y = d7c.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    yf2Var.g = Y;
                    Y.setCallback(dg2Var);
                } else {
                    z = false;
                }
                k3a k3aVar = yf2Var.g;
                float f5 = f3;
                if (k3aVar != null) {
                    k3aVar.setBounds((int) M4, M3, (int) min, cn.M(36.0f) + M3);
                    yf2Var.g.draw(canvas);
                }
                if (z3 || (t71Var = yf2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = t71Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (yf2Var.d != null) {
                    canvas.save();
                    canvas.translate(yf2Var.c + M4, cn.M(10.5f) + M3);
                    yf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += yf2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
