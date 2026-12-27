// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ei2 implements ird {
    public boolean a = false;
    public final /* synthetic */ si2 b;

    public ei2(si2 si2Var) {
        this.b = si2Var;
    }

    @Override // ird
    public final void a(float f) {
        ArrayList arrayList;
        si2 si2Var = this.b;
        qi2 qi2Var = si2Var.p1;
        if (f == 0.0f && !this.a) {
            if (qi2Var != null && (arrayList = qi2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ri2) obj).c = si2Var.F1 ? 1 : 0;
                }
            }
            if (!si2Var.H1) {
                for (int i2 = 0; i2 < qi2Var.b(); i2++) {
                    ((ri2) qi2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        qi9 qi9Var = si2Var.x1;
        int i3 = fqd.xi;
        int u0 = fqd.u0(i3, si2Var.K0);
        si2Var.c2 = u0;
        qi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        si2Var.u0(fqd.u0(fqd.U6, si2Var.K0));
        if (si2Var.H1) {
            for (int i4 = 0; i4 < qi2Var.b(); i4++) {
                ((ri2) qi2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            si2Var.H1 = false;
            this.a = false;
        }
        si2Var.P0();
        qfa qfaVar = si2Var.R1;
        if (qfaVar != null) {
            int M = an.M(0.0f);
            int u02 = fqd.u0(fqd.X5, si2Var.K0);
            int p = fr2.p(fqd.u0(i3, si2Var.K0), 76);
            qfaVar.setBackground(fqd.h0(M, M, M, M, u02, p, p));
        }
        ip ipVar = si2Var.S1;
        if (ipVar != null) {
            ipVar.setTextColor(fqd.u0(i3, si2Var.K0));
        }
        int u03 = fqd.u0(fqd.b5, si2Var.K0);
        si2Var.d2 = u03;
        si2Var.p0(u03);
    }

    @Override // ird
    public final void b() {
        this.b.D0();
    }
}
