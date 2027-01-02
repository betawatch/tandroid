// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sd2 implements gwe {
    public boolean a = false;
    public final /* synthetic */ be2 b;

    public sd2(be2 be2Var) {
        this.b = be2Var;
    }

    @Override // gwe
    public final void a(float f) {
        ArrayList arrayList;
        be2 be2Var = this.b;
        zd2 zd2Var = be2Var.p1;
        if (f == 0.0f && !this.a) {
            if (zd2Var != null && (arrayList = zd2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ae2) obj).c = be2Var.F1 ? 1 : 0;
                }
            }
            if (!be2Var.H1) {
                for (int i2 = 0; i2 < zd2Var.b(); i2++) {
                    ((ae2) zd2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        n39 n39Var = be2Var.x1;
        int i3 = eve.xi;
        int u0 = eve.u0(i3, be2Var.K0);
        be2Var.c2 = u0;
        n39Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        be2Var.u0(eve.u0(eve.U6, be2Var.K0));
        if (be2Var.H1) {
            for (int i4 = 0; i4 < zd2Var.b(); i4++) {
                ((ae2) zd2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            be2Var.H1 = false;
            this.a = false;
        }
        be2Var.P0();
        ey9 ey9Var = be2Var.R1;
        if (ey9Var != null) {
            int M = pm.M(0.0f);
            int u02 = eve.u0(eve.X5, be2Var.K0);
            int p = im2.p(eve.u0(i3, be2Var.K0), 76);
            ey9Var.setBackground(eve.h0(M, M, M, M, u02, p, p));
        }
        xo xoVar = be2Var.S1;
        if (xoVar != null) {
            xoVar.setTextColor(eve.u0(i3, be2Var.K0));
        }
        int u03 = eve.u0(eve.b5, be2Var.K0);
        be2Var.d2 = u03;
        be2Var.p0(u03);
    }

    @Override // gwe
    public final void b() {
        this.b.D0();
    }
}
