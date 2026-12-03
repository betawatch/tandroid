// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nd2 {
    public final md2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public nd2(md2 md2Var) {
        this.a = md2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        md2 md2Var = this.a;
        md2Var.B0(0);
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
            md2Var.v0 = pl.M(60.0f) + md2Var.v0;
            if (z4 != this.f) {
                this.f = 0;
                int D = op8.D(75.0f, md2Var.e7, i);
                float O = (md2Var.e7 - pl.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(md2.x0(5, qf6.M0(2131743191, "ViewContact"), D, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(md2.x0(30, qf6.M0(2131745129, "SharedContactMessage"), D, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(md2.x0(31, qf6.M0(2131745130, "SharedContactAdd"), D, O));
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
        md2 md2Var = this.a;
        Drawable[] drawableArr = md2Var.J2;
        vl vlVar = md2Var.U0;
        kg9 kg9Var = md2Var.t8;
        if (kg9Var == null) {
            kg9Var = new kg9(md2Var);
            md2Var.t8 = kg9Var;
        }
        int a = kg9Var.a(md2Var.T5, md2Var.za, md2Var.Aa, md2Var.gc, 4);
        if (md2Var.Wa == null) {
            md2Var.Wa = new u51(md2Var, 2.0f, 2.0f);
        }
        int M = (int) (vlVar.L0 - pl.M(13.0f));
        int M2 = md2Var.h7 - pl.M(62.0f);
        ha9 ha9Var = md2Var.O;
        if (!ha9Var.p) {
            M2 -= ha9Var.n;
        }
        if (md2Var.A7) {
            M2 -= pl.M(md2Var.J3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (md2Var.v2 == null) {
            md2Var.v2 = new RectF();
        }
        float backgroundDrawableRight = (md2Var.getBackgroundDrawableRight() - (pl.M(10.0f) + ((!md2Var.T5.P3() || md2Var.F6 || md2Var.K) ? 0 : pl.M(6.0f)))) - md2Var.getExtraTextX();
        td2 td2Var = md2Var.yb;
        if (td2Var.x0) {
            backgroundDrawableRight += td2Var.i0;
        }
        md2Var.v2.set(M, vlVar.M0 - pl.M(9.0f), backgroundDrawableRight, pl.M(38.0f) + i);
        float a2 = md2Var.Wa.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, md2Var.v2.centerX(), md2Var.v2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            md2Var.L2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (vlVar.M0 - pl.M(9.0f)), (int) backgroundDrawableRight, pl.M(38.0f) + i);
            if (md2Var.I2 != wtb.p1(0.1f, md2Var.t8.h())) {
                Drawable drawable2 = drawableArr[0];
                int p1 = wtb.p1(0.1f, md2Var.t8.h());
                md2Var.I2 = p1;
                wtb.F1(drawable2, p1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(mka.T0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        md2Var.t8.c(floor, floor, floor, 1.0f, canvas, md2Var.v2);
        md2Var.t8.f(canvas, md2Var.v2, 1.0f);
        wtb.R2.setColor(a);
        wtb.S2.setColor(wtb.v0(wtb.Xd, md2Var.gc));
        if (md2Var.T5.P3()) {
            wtb.S2.setColor(wtb.v0(wtb.Wc, md2Var.gc));
        } else {
            wtb.S2.setColor(wtb.v0(wtb.Vc, md2Var.gc));
        }
        if (md2Var.o2 != null) {
            canvas.save();
            canvas.translate(vlVar.L0 + vlVar.N0 + pl.M(9.0f), pl.M(27.0f) + md2Var.kb);
            fva.g(canvas, md2Var.o2);
            canvas.restore();
        }
        if (md2Var.h3 != null) {
            canvas.save();
            canvas.translate(vlVar.L0 + vlVar.N0 + pl.M(9.0f), pl.M(50.0f) + md2Var.kb);
            fva.g(canvas, md2Var.h3);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            wtb.M2.setColor(a);
            wtb.Y1.setColor(wtb.p1(0.1f, a));
            int alpha = wtb.M2.getAlpha();
            wtb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(md2Var.v2.left + pl.M(10.0f), pl.M(f) + i, md2Var.v2.right - pl.M(7.0f), Math.max(1, pl.M(0.66f)) + pl.M(f) + i, wtb.M2);
            wtb.M2.setAlpha(alpha);
            int M3 = pl.M(f) + i;
            float M4 = pl.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = md2Var.t8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                id2 id2Var = (id2) this.g.get(i4);
                float f4 = id2Var.b;
                RectF rectF = id2Var.e;
                float min = Math.min(f4 + M4, md2Var.v2.right);
                rectF.set(M4, M3, min, pl.M(36.0f) + M3);
                if (z4 && id2Var.g == null) {
                    md2Var.hb = i3;
                    z = false;
                    fg0 a0 = wtb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    id2Var.g = a0;
                    a0.setCallback(md2Var);
                } else {
                    z = false;
                }
                fg0 fg0Var = id2Var.g;
                float f5 = f3;
                if (fg0Var != null) {
                    fg0Var.setBounds((int) M4, M3, (int) min, pl.M(36.0f) + M3);
                    id2Var.g.draw(canvas);
                }
                if (z3 || (u51Var = id2Var.f) == null) {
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
                if (id2Var.d != null) {
                    canvas.save();
                    canvas.translate(id2Var.c + M4, pl.M(10.5f) + M3);
                    id2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += id2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
