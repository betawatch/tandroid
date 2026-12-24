// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fg2 {
    public final eg2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public fg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        eg2 eg2Var = this.a;
        eg2Var.B0(0);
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
            eg2Var.y0 = cn.M(60.0f) + eg2Var.y0;
            if (z4 != this.f) {
                this.f = 0;
                int E = j19.E(75.0f, eg2Var.j7, i);
                float O = (eg2Var.j7 - cn.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(eg2.x0(5, xo6.M0(2131742999, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(eg2.x0(30, xo6.M0(2131744970, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(eg2.x0(31, xo6.M0(2131744971, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        v71 v71Var;
        eg2 eg2Var = this.a;
        Drawable[] drawableArr = eg2Var.M2;
        sf2 sf2Var = eg2Var.X0;
        ss9 ss9Var = eg2Var.y8;
        if (ss9Var == null) {
            ss9Var = new ss9(eg2Var);
            eg2Var.y8 = ss9Var;
        }
        int a = ss9Var.a(eg2Var.W5, eg2Var.Ia, eg2Var.Ja, eg2Var.pc, 4);
        if (eg2Var.fb == null) {
            eg2Var.fb = new v71(eg2Var, 2.0f, 2.0f);
        }
        int M = (int) (sf2Var.O0 - cn.M(13.0f));
        int M2 = eg2Var.m7 - cn.M(62.0f);
        qm9 qm9Var = eg2Var.R;
        if (!qm9Var.p) {
            M2 -= qm9Var.n;
        }
        if (eg2Var.F7) {
            M2 -= cn.M(eg2Var.Y3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (eg2Var.y2 == null) {
            eg2Var.y2 = new RectF();
        }
        float backgroundDrawableRight = (eg2Var.getBackgroundDrawableRight() - (cn.M(10.0f) + ((!eg2Var.W5.a4() || eg2Var.I6 || eg2Var.M) ? 0 : cn.M(6.0f)))) - eg2Var.getExtraTextX();
        lg2 lg2Var = eg2Var.Hb;
        if (lg2Var.x0) {
            backgroundDrawableRight += lg2Var.i0;
        }
        eg2Var.y2.set(M, sf2Var.P0 - cn.M(9.0f), backgroundDrawableRight, cn.M(38.0f) + i);
        float a2 = eg2Var.fb.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, eg2Var.y2.centerX(), eg2Var.y2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            eg2Var.O2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (sf2Var.P0 - cn.M(9.0f)), (int) backgroundDrawableRight, cn.M(38.0f) + i);
            if (eg2Var.L2 != l8c.q1(0.1f, eg2Var.y8.h())) {
                Drawable drawable2 = drawableArr[0];
                int q1 = l8c.q1(0.1f, eg2Var.y8.h());
                eg2Var.L2 = q1;
                l8c.G1(drawable2, q1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(yxa.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        eg2Var.y8.c(floor, floor, floor, 1.0f, canvas, eg2Var.y2);
        eg2Var.y8.f(canvas, eg2Var.y2, 1.0f);
        l8c.L2.setColor(a);
        l8c.M2.setColor(l8c.u0(l8c.Rd, eg2Var.pc));
        if (eg2Var.W5.a4()) {
            l8c.M2.setColor(l8c.u0(l8c.Qc, eg2Var.pc));
        } else {
            l8c.M2.setColor(l8c.u0(l8c.Pc, eg2Var.pc));
        }
        if (eg2Var.r2 != null) {
            canvas.save();
            canvas.translate(sf2Var.O0 + sf2Var.Q0 + cn.M(9.0f), cn.M(27.0f) + eg2Var.tb);
            eg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (eg2Var.k3 != null) {
            canvas.save();
            canvas.translate(sf2Var.O0 + sf2Var.Q0 + cn.M(9.0f), cn.M(50.0f) + eg2Var.tb);
            eg2Var.k3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            l8c.G2.setColor(a);
            l8c.W1.setColor(l8c.q1(0.1f, a));
            int alpha = l8c.G2.getAlpha();
            l8c.G2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(eg2Var.y2.left + cn.M(10.0f), cn.M(f) + i, eg2Var.y2.right - cn.M(7.0f), Math.max(1, cn.M(0.66f)) + cn.M(f) + i, l8c.G2);
            l8c.G2.setAlpha(alpha);
            int M3 = cn.M(f) + i;
            float M4 = cn.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = eg2Var.y8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                zf2 zf2Var = (zf2) this.g.get(i4);
                float f4 = zf2Var.b;
                RectF rectF = zf2Var.e;
                float min = Math.min(f4 + M4, eg2Var.y2.right);
                rectF.set(M4, M3, min, cn.M(36.0f) + M3);
                if (z4 && zf2Var.g == null) {
                    eg2Var.qb = i3;
                    z = false;
                    l4a Y = l8c.Y(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    zf2Var.g = Y;
                    Y.setCallback(eg2Var);
                } else {
                    z = false;
                }
                l4a l4aVar = zf2Var.g;
                float f5 = f3;
                if (l4aVar != null) {
                    l4aVar.setBounds((int) M4, M3, (int) min, cn.M(36.0f) + M3);
                    zf2Var.g.draw(canvas);
                }
                if (z3 || (v71Var = zf2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = v71Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (zf2Var.d != null) {
                    canvas.save();
                    canvas.translate(zf2Var.c + M4, cn.M(10.5f) + M3);
                    zf2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += zf2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
