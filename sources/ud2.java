// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ud2 {
    public final td2 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f = 0;
    public ArrayList g;
    public boolean h;

    public ud2(td2 td2Var) {
        this.a = td2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i;
        boolean z;
        td2 td2Var = this.a;
        td2Var.C0(0);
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
            td2Var.u0 = am.M(60.0f) + td2Var.u0;
            if (z4 != this.f) {
                this.f = 0;
                int E = zr8.E(75.0f, td2Var.d7, i);
                float O = (td2Var.d7 - am.O(37.0f)) / i;
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    this.g = new ArrayList(i);
                } else {
                    arrayList.clear();
                }
                if (this.d) {
                    this.f |= 1;
                    this.g.add(td2.x0(5, jh6.M0(2131743127, "ViewContact"), E, O));
                }
                if (this.c) {
                    this.f |= 2;
                    this.g.add(td2.x0(30, jh6.M0(2131745067, "SharedContactMessage"), E, O));
                }
                if (this.e) {
                    this.f |= 4;
                    this.g.add(td2.x0(31, jh6.M0(2131745068, "SharedContactAdd"), E, O));
                }
            }
        }
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        e61 e61Var;
        td2 td2Var = this.a;
        Drawable[] drawableArr = td2Var.I2;
        gm gmVar = td2Var.T0;
        ui9 ui9Var = td2Var.s8;
        if (ui9Var == null) {
            ui9Var = new ui9(td2Var);
            td2Var.s8 = ui9Var;
        }
        int a = ui9Var.a(td2Var.S5, td2Var.ya, td2Var.za, td2Var.fc, 4);
        if (td2Var.Va == null) {
            td2Var.Va = new e61(td2Var, 2.0f, 2.0f);
        }
        int M = (int) (gmVar.L0 - am.M(13.0f));
        int M2 = td2Var.g7 - am.M(62.0f);
        tc9 tc9Var = td2Var.N;
        if (!tc9Var.p) {
            M2 -= tc9Var.n;
        }
        if (td2Var.z7) {
            M2 -= am.M(td2Var.K3() ? 39.3f : 41.0f);
        }
        int i = M2;
        if (td2Var.u2 == null) {
            td2Var.u2 = new RectF();
        }
        float backgroundDrawableRight = (td2Var.getBackgroundDrawableRight() - (am.M(10.0f) + ((!td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? 0 : am.M(6.0f)))) - td2Var.getExtraTextX();
        ae2 ae2Var = td2Var.xb;
        if (ae2Var.x0) {
            backgroundDrawableRight += ae2Var.i0;
        }
        td2Var.u2.set(M, gmVar.M0 - am.M(9.0f), backgroundDrawableRight, am.M(38.0f) + i);
        float a2 = td2Var.Va.a(0.0125f);
        boolean z3 = a2 != 1.0f;
        if (z3) {
            canvas.save();
            canvas.scale(a2, a2, td2Var.u2.centerX(), td2Var.u2.centerY());
        }
        Drawable drawable = drawableArr[0];
        if (drawable != null) {
            td2Var.K2[0] = 0;
            f = 2.0f;
            drawable.setBounds(M, (int) (gmVar.M0 - am.M(9.0f)), (int) backgroundDrawableRight, am.M(38.0f) + i);
            if (td2Var.H2 != jwb.r1(0.1f, td2Var.s8.h())) {
                Drawable drawable2 = drawableArr[0];
                int r1 = jwb.r1(0.1f, td2Var.s8.h());
                td2Var.H2 = r1;
                jwb.H1(drawable2, r1, true);
            }
            drawableArr[0].draw(canvas);
        } else {
            f = 2.0f;
        }
        float floor = (float) Math.floor(uma.T0 / 3.0f);
        int i2 = (int) floor;
        float f3 = 1.0f;
        td2Var.s8.c(floor, floor, floor, 1.0f, canvas, td2Var.u2);
        td2Var.s8.f(canvas, td2Var.u2, 1.0f);
        jwb.R2.setColor(a);
        jwb.S2.setColor(jwb.w0(jwb.Xd, td2Var.fc));
        if (td2Var.S5.P3()) {
            jwb.S2.setColor(jwb.w0(jwb.Wc, td2Var.fc));
        } else {
            jwb.S2.setColor(jwb.w0(jwb.Vc, td2Var.fc));
        }
        if (td2Var.n2 != null) {
            canvas.save();
            canvas.translate(gmVar.L0 + gmVar.N0 + am.M(9.0f), am.M(27.0f) + td2Var.jb);
            td2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (td2Var.g3 != null) {
            canvas.save();
            canvas.translate(gmVar.L0 + gmVar.N0 + am.M(9.0f), am.M(50.0f) + td2Var.jb);
            td2Var.g3.draw(canvas);
            canvas.restore();
        }
        ArrayList arrayList = this.g;
        if (arrayList != null && arrayList.size() > 0) {
            jwb.M2.setColor(a);
            jwb.Y1.setColor(jwb.r1(0.1f, a));
            int alpha = jwb.M2.getAlpha();
            jwb.M2.setAlpha((int) (alpha * 0.18f));
            canvas.drawRect(td2Var.u2.left + am.M(10.0f), am.M(f) + i, td2Var.u2.right - am.M(7.0f), Math.max(1, am.M(0.66f)) + am.M(f) + i, jwb.M2);
            jwb.M2.setAlpha(alpha);
            int M3 = am.M(f) + i;
            float M4 = am.M(3.0f) + M;
            ArrayList arrayList2 = this.g;
            boolean z4 = arrayList2 != null && arrayList2.size() > 1;
            int i3 = td2Var.s8.x;
            int i4 = 0;
            while (i4 < this.g.size()) {
                pd2 pd2Var = (pd2) this.g.get(i4);
                float f4 = pd2Var.b;
                RectF rectF = pd2Var.e;
                float min = Math.min(f4 + M4, td2Var.u2.right);
                rectF.set(M4, M3, min, am.M(36.0f) + M3);
                if (z4 && pd2Var.g == null) {
                    td2Var.gb = i3;
                    z = false;
                    pg0 a0 = jwb.a0(i3, 0, 0, i4 == this.g.size() - 1 ? i2 : 0, 0);
                    pd2Var.g = a0;
                    a0.setCallback(td2Var);
                } else {
                    z = false;
                }
                pg0 pg0Var = pd2Var.g;
                float f5 = f3;
                if (pg0Var != null) {
                    pg0Var.setBounds((int) M4, M3, (int) min, am.M(36.0f) + M3);
                    pd2Var.g.draw(canvas);
                }
                if (z3 || (e61Var = pd2Var.f) == null) {
                    z2 = z;
                    f2 = f5;
                } else {
                    f2 = e61Var.a(0.02f);
                    z2 = f2 != f5 ? true : z;
                }
                if (z2) {
                    canvas.save();
                    canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                }
                if (pd2Var.d != null) {
                    canvas.save();
                    canvas.translate(pd2Var.c + M4, am.M(10.5f) + M3);
                    pd2Var.d.draw(canvas);
                    canvas.restore();
                }
                if (z2) {
                    canvas.restore();
                }
                M4 += pd2Var.b;
                i4++;
                f3 = f5;
            }
        }
        if (z3) {
            canvas.restore();
        }
    }
}
