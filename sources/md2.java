// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class md2 {
    public final ld2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public md2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        ld2 ld2Var = this.a;
        ld2Var.B0(0);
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
            ld2Var.v0 = ol.M(60.0f) + ld2Var.v0;
            if (z4 != this.f) {
                this.f = 0;
                int D = op8.D(75.0f, ld2Var.e7, i);
                float O = (ld2Var.e7 - ol.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(ld2.x0(5, pf6.M0(2131743194, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(ld2.x0(30, pf6.M0(2131745132, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(ld2.x0(31, pf6.M0(2131745133, "SharedContactAdd"), D, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        t51 t51Var;
        ld2 ld2Var = this.a;
        Drawable[] drawableArr = ld2Var.J2;
        ul ulVar = ld2Var.U0;
        kg9 kg9Var = ld2Var.t8;
        if (kg9Var == null) {
            kg9Var = new kg9(ld2Var);
            ld2Var.t8 = kg9Var;
        }
        int a = kg9Var.a(ld2Var.T5, ld2Var.za, ld2Var.Aa, ld2Var.gc, 4);
        if (ld2Var.Wa == null) {
            ld2Var.Wa = new t51(ld2Var, 2.0f, 2.0f);
        }
        int M = (int) (ulVar.L0 - ol.M(13.0f));
        int M2 = ld2Var.h7 - ol.M(62.0f);
        ga9 ga9Var = ld2Var.O;
        if (!ga9Var.p) {
            M2 -= ga9Var.n;
        }
        if (ld2Var.A7) {
            M2 -= ol.M(ld2Var.J3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (ld2Var.v2 == null) {
            ld2Var.v2 = new RectF();
        }
        float backgroundDrawableRight = (ld2Var.getBackgroundDrawableRight() - (ol.M(10.0f) + ((!ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? 0 : ol.M(6.0f)))) - ld2Var.getExtraTextX();
        sd2 sd2Var = ld2Var.yb;
        if (sd2Var.x0) {
            backgroundDrawableRight += sd2Var.i0;
        }
        ld2Var.v2.set(M, ulVar.M0 - ol.M(9.0f), backgroundDrawableRight, ol.M(38.0f) + i);
        float a2 = ld2Var.Wa.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, ld2Var.v2.centerX(), ld2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            ld2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (ulVar.M0 - ol.M(9.0f)), (int) backgroundDrawableRight, ol.M(38.0f) + i);
            if (ld2Var.I2 != xtb.p1(0.1f, ld2Var.t8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = xtb.p1(0.1f, ld2Var.t8.h());
                ld2Var.I2 = p1;
                xtb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(mka.T0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        ld2Var.t8.c(floor, floor, floor, 1.0f, canvas, ld2Var.v2);
        ld2Var.t8.f(canvas, ld2Var.v2, 1.0f);
        xtb.R2.setColor(a);
        xtb.S2.setColor(xtb.v0(xtb.Xd, ld2Var.gc));
        if (ld2Var.T5.O3()) {
            xtb.S2.setColor(xtb.v0(xtb.Wc, ld2Var.gc));
        } else {
            xtb.S2.setColor(xtb.v0(xtb.Vc, ld2Var.gc));
        }
        if (ld2Var.o2 != null) {
            canvas.save();
            canvas.translate(ulVar.L0 + ulVar.N0 + ol.M(9.0f), ol.M(27.0f) + ld2Var.kb);
            fva.g(canvas, ld2Var.o2);
            canvas.restore();
        }
        if (ld2Var.h3 != null) {
            canvas.save();
            canvas.translate(ulVar.L0 + ulVar.N0 + ol.M(9.0f), ol.M(50.0f) + ld2Var.kb);
            fva.g(canvas, ld2Var.h3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            xtb.M2.setColor(a);
            xtb.Y1.setColor(xtb.p1(0.1f, a));
            int alpha = xtb.M2.getAlpha();
            xtb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(ld2Var.v2.left + ol.M(10.0f), ol.M(f) + i, ld2Var.v2.right - ol.M(7.0f), Math.max(1, ol.M(0.66f)) + ol.M(f) + i, xtb.M2);
            xtb.M2.setAlpha(alpha);
            int M3 = ol.M(f) + i;
            float M4 = ol.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = ld2Var.t8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                hd2 hd2Var = (hd2) this.g.get(i4);
                float f4 = hd2Var.b;
                RectF rectF = hd2Var.e;
                float min = Math.min(f4 + M4, ld2Var.v2.right);
                rectF.set(M4, M3, min, ol.M(36.0f) + M3);
                if (z4 && hd2Var.g == null) {
                    ld2Var.hb = i3;
                    z = false;
                    eg0 a0 = xtb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    hd2Var.g = a0;
                    a0.setCallback(ld2Var);
                } else {
                    z = false;
                }
                eg0 eg0Var = hd2Var.g;
                float f5 = f3;
                if (eg0Var != null) {
                    eg0Var.setBounds((int) M4, M3, (int) min, ol.M(36.0f) + M3);
                    hd2Var.g.draw(canvas);
                }
                if (z3 || (t51Var = hd2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = t51Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (hd2Var.d != null) {
                    canvas.save();
                    canvas.translate(hd2Var.c + M4, ol.M(10.5f) + M3);
                    hd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += hd2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
