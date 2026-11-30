// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gc2 {
    public final fc2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public gc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        fc2 fc2Var = this.a;
        fc2Var.B0(0);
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
            fc2Var.v0 = hl.M(60.0f) + fc2Var.v0;
            if (z4 != this.f) {
                this.f = 0;
                int D = tn8.D(75.0f, fc2Var.b7, i);
                float O = (fc2Var.b7 - hl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(fc2.x0(5, xd6.M0(2131743200, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(fc2.x0(30, xd6.M0(2131745137, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(fc2.x0(31, xd6.M0(2131745138, "SharedContactAdd"), D, O));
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
        fc2 fc2Var = this.a;
        Drawable[] drawableArr = fc2Var.J2;
        nl nlVar = fc2Var.U0;
        qe9 qe9Var = fc2Var.q8;
        if (qe9Var == null) {
            qe9Var = new qe9(fc2Var);
            fc2Var.q8 = qe9Var;
        }
        int a = qe9Var.a(fc2Var.Q5, fc2Var.wa, fc2Var.xa, fc2Var.dc, 4);
        if (fc2Var.Ta == null) {
            fc2Var.Ta = new w41(fc2Var, 2.0f, 2.0f);
        }
        int M = (int) (nlVar.L0 - hl.M(13.0f));
        int M2 = fc2Var.e7 - hl.M(62.0f);
        l89 l89Var = fc2Var.O;
        if (!l89Var.p) {
            M2 -= l89Var.n;
        }
        if (fc2Var.x7) {
            M2 -= hl.M(fc2Var.I3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (fc2Var.v2 == null) {
            fc2Var.v2 = new RectF();
        }
        float backgroundDrawableRight = (fc2Var.getBackgroundDrawableRight() - (hl.M(10.0f) + ((!fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? 0 : hl.M(6.0f)))) - fc2Var.getExtraTextX();
        mc2 mc2Var = fc2Var.vb;
        if (mc2Var.x0) {
            backgroundDrawableRight += mc2Var.i0;
        }
        fc2Var.v2.set(M, nlVar.M0 - hl.M(9.0f), backgroundDrawableRight, hl.M(38.0f) + i);
        float a2 = fc2Var.Ta.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, fc2Var.v2.centerX(), fc2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            fc2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (nlVar.M0 - hl.M(9.0f)), (int) backgroundDrawableRight, hl.M(38.0f) + i);
            if (fc2Var.I2 != xrb.p1(0.1f, fc2Var.q8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = xrb.p1(0.1f, fc2Var.q8.h());
                fc2Var.I2 = p1;
                xrb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(qia.U0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        fc2Var.q8.c(floor, floor, floor, 1.0f, canvas, fc2Var.v2);
        fc2Var.q8.f(canvas, fc2Var.v2, 1.0f);
        xrb.R2.setColor(a);
        xrb.S2.setColor(xrb.v0(xrb.Xd, fc2Var.dc));
        if (fc2Var.Q5.O3()) {
            xrb.S2.setColor(xrb.v0(xrb.Wc, fc2Var.dc));
        } else {
            xrb.S2.setColor(xrb.v0(xrb.Vc, fc2Var.dc));
        }
        if (fc2Var.o2 != null) {
            canvas.save();
            canvas.translate(nlVar.L0 + nlVar.N0 + hl.M(9.0f), hl.M(27.0f) + fc2Var.hb);
            hta.g(canvas, fc2Var.o2);
            canvas.restore();
        }
        if (fc2Var.e3 != null) {
            canvas.save();
            canvas.translate(nlVar.L0 + nlVar.N0 + hl.M(9.0f), hl.M(50.0f) + fc2Var.hb);
            hta.g(canvas, fc2Var.e3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            xrb.M2.setColor(a);
            xrb.Y1.setColor(xrb.p1(0.1f, a));
            int alpha = xrb.M2.getAlpha();
            xrb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(fc2Var.v2.left + hl.M(10.0f), hl.M(f) + i, fc2Var.v2.right - hl.M(7.0f), Math.max(1, hl.M(0.66f)) + hl.M(f) + i, xrb.M2);
            xrb.M2.setAlpha(alpha);
            int M3 = hl.M(f) + i;
            float M4 = hl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = fc2Var.q8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                bc2 bc2Var = (bc2) this.g.get(i4);
                float f4 = bc2Var.b;
                RectF rectF = bc2Var.e;
                float min = Math.min(f4 + M4, fc2Var.v2.right);
                rectF.set(M4, M3, min, hl.M(36.0f) + M3);
                if (z4 && bc2Var.g == null) {
                    fc2Var.eb = i3;
                    z = false;
                    hf0 a0 = xrb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    bc2Var.g = a0;
                    a0.setCallback(fc2Var);
                } else {
                    z = false;
                }
                hf0 hf0Var = bc2Var.g;
                float f5 = f3;
                if (hf0Var != null) {
                    hf0Var.setBounds((int) M4, M3, (int) min, hl.M(36.0f) + M3);
                    bc2Var.g.draw(canvas);
                }
                if (z3 || (w41Var = bc2Var.f) == null) {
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
                if (bc2Var.d != null) {
                    canvas.save();
                    canvas.translate(bc2Var.c + M4, hl.M(10.5f) + M3);
                    bc2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += bc2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
