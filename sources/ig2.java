// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ig2 implements jzb {
    public boolean a = false;
    public final /* synthetic */ vg2 b;

    public ig2(vg2 vg2Var) {
        this.b = vg2Var;
    }

    @Override // jzb
    public final void a(float f) {
        ArrayList arrayList;
        vg2 vg2Var = this.b;
        tg2 tg2Var = vg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (tg2Var != null && (arrayList = tg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ug2) obj).c = vg2Var.C1 ? 1 : 0;
                }
            }
            if (!vg2Var.E1) {
                for (int i2 = 0; i2 < tg2Var.b(); i2++) {
                    ((ug2) tg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        gb9 gb9Var = vg2Var.u1;
        int i3 = gyb.xi;
        int u0 = gyb.u0(i3, vg2Var.H0);
        vg2Var.Z1 = u0;
        gb9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        vg2Var.t0(gyb.u0(gyb.U6, vg2Var.H0));
        if (vg2Var.E1) {
            for (int i4 = 0; i4 < tg2Var.b(); i4++) {
                ((ug2) tg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            vg2Var.E1 = false;
            this.a = false;
        }
        vg2Var.O0();
        p7a p7aVar = vg2Var.O1;
        if (p7aVar != null) {
            int M = bm.M(0.0f);
            int u02 = gyb.u0(gyb.X5, vg2Var.H0);
            int o = hp2.o(gyb.u0(i3, vg2Var.H0), 76);
            p7aVar.setBackground(gyb.g0(M, M, M, M, u02, o, o));
        }
        jo joVar = vg2Var.P1;
        if (joVar != null) {
            joVar.setTextColor(gyb.u0(i3, vg2Var.H0));
        }
        int u03 = gyb.u0(gyb.b5, vg2Var.H0);
        vg2Var.a2 = u03;
        vg2Var.o0(u03);
    }

    @Override // jzb
    public final void b() {
        this.b.C0();
    }
}
