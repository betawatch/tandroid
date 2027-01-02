// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ob2 {
    public final nb2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public ob2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        nb2 nb2Var = this.a;
        nb2Var.B0(0);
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
            nb2Var.y0 = pm.M(60.0f) + nb2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = qm8.E(75.0f, nb2Var.j7, i);
                float O = (nb2Var.j7 - pm.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(nb2.w0(5, md6.M0(2131742903, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(nb2.w0(30, md6.M0(2131744940, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(nb2.w0(31, md6.M0(2131744941, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        u51 u51Var;
        nb2 nb2Var = this.a;
        Drawable[] drawableArr = nb2Var.M2;
        bb2 bb2Var = nb2Var.X0;
        wb9 wb9Var = nb2Var.y8;
        if (wb9Var == null) {
            wb9Var = new wb9(nb2Var);
            nb2Var.y8 = wb9Var;
        }
        int a = wb9Var.a(nb2Var.W5, nb2Var.Va, nb2Var.Wa, nb2Var.Dc, 4);
        if (nb2Var.sb == null) {
            nb2Var.sb = new u51(nb2Var, 2.0f, 2.0f);
        }
        int M = (int) (bb2Var.O0 - pm.M(13.0f));
        int M2 = nb2Var.m7 - pm.M(62.0f);
        b69 b69Var = nb2Var.R;
        if (!b69Var.p) {
            M2 -= b69Var.n;
        }
        if (nb2Var.F7) {
            M2 -= pm.M(nb2Var.c4() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (nb2Var.y2 == null) {
            nb2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (nb2Var.getBackgroundDrawableRight() - (pm.M(10.0f) + ((!nb2Var.W5.c4() || nb2Var.I6 || nb2Var.M) ? 0 : pm.M(6.0f)))) - nb2Var.getExtraTextX();
        tb2 tb2Var = nb2Var.Vb;
        if (tb2Var.x0) {
            backgroundDrawableRight += tb2Var.i0;
        }
        nb2Var.y2.set(M, bb2Var.P0 - pm.M(9.0f), backgroundDrawableRight, pm.M(38.0f) + i);
        float a2 = nb2Var.sb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, nb2Var.y2.centerX(), nb2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            nb2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (bb2Var.P0 - pm.M(9.0f)), (int) backgroundDrawableRight, pm.M(38.0f) + i);
            if (nb2Var.L2 != eve.q1(0.1f, nb2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = eve.q1(0.1f, nb2Var.y8.h());
                nb2Var.L2 = q1;
                eve.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(yda.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        nb2Var.y8.c(floor, floor, floor, 1.0f, canvas, nb2Var.y2);
        nb2Var.y8.f(canvas, nb2Var.y2, 1.0f);
        eve.L2.setColor(a);
        eve.M2.setColor(eve.u0(eve.Rd, nb2Var.Dc));
        if (nb2Var.W5.c4()) {
            eve.M2.setColor(eve.u0(eve.Qc, nb2Var.Dc));
        } else {
            eve.M2.setColor(eve.u0(eve.Pc, nb2Var.Dc));
        }
        if (nb2Var.r2 != null) {
            canvas.save();
            canvas.translate(bb2Var.O0 + bb2Var.Q0 + pm.M(9.0f), pm.M(27.0f) + nb2Var.Gb);
            nb2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (nb2Var.k3 != null) {
            canvas.save();
            canvas.translate(bb2Var.O0 + bb2Var.Q0 + pm.M(9.0f), pm.M(50.0f) + nb2Var.Gb);
            nb2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            eve.G2.setColor(a);
            eve.W1.setColor(eve.q1(0.1f, a));
            int alpha = eve.G2.getAlpha();
            eve.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(nb2Var.y2.left + pm.M(10.0f), pm.M(f) + i, nb2Var.y2.right - pm.M(7.0f), Math.max(1, pm.M(0.66f)) + pm.M(f) + i, eve.G2);
            eve.G2.setAlpha(alpha);
            int M3 = pm.M(f) + i;
            float M4 = pm.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = nb2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                ib2 ib2Var = (ib2) this.g.get(i4);
                float f4 = ib2Var.b;
                RectF rectF = ib2Var.e;
                float min = Math.min(f4 + M4, nb2Var.y2.right);
                rectF.set(M4, M3, min, pm.M(36.0f) + M3);
                if (z4 && ib2Var.g == null) {
                    nb2Var.Db = i3;
                    z = false;
                    km9 Y = eve.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    ib2Var.g = Y;
                    Y.setCallback(nb2Var);
                } else {
                    z = false;
                }
                km9 km9Var = ib2Var.g;
                float f5 = f3;
                if (km9Var != null) {
                    km9Var.setBounds((int) M4, M3, (int) min, pm.M(36.0f) + M3);
                    ib2Var.g.draw(canvas);
                }
                if (z3 || (u51Var = ib2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = u51Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (ib2Var.d != null) {
                    canvas.save();
                    canvas.translate(ib2Var.c + M4, pm.M(10.5f) + M3);
                    ib2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += ib2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
