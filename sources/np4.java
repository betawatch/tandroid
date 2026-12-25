// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class np4 extends tn9 {
    public final /* synthetic */ vp4 c;

    public np4(vp4 vp4Var) {
        this.c = vp4Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        vp4 vp4Var = this.c;
        ArrayList arrayList = vp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vp4Var.R ? 1 : 0);
    }

    @Override // zn9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            am3 am3Var = (am3) vo9Var.a;
            vp4 vp4Var = this.c;
            qh7 qh7Var = (qh7) vp4Var.f.get(i);
            am3Var.R = vp4Var.t0;
            am3Var.b0(qh7.E0(qh7Var.k), qh7Var, qh7Var.k.date, false, false);
            am3Var.v2 = i != b() - 1;
            am3Var.getViewTreeObserver().addOnPreDrawListener(new c72(this, am3Var, qh7Var, am3Var.getMessage() != null && am3Var.getMessage().i1() == qh7Var.i1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [rh5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [nt4] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        wr3 wr3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            wr3Var = new wr3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new rh5(viewGroup.getContext(), null);
                r2.setText(uo6.M0(2131745318, null));
                return jz6.h(r2, r2, -1, -2);
            }
            ?? nt4Var = new nt4(viewGroup.getContext(), null);
            nt4Var.setIsSingleCell(true);
            nt4Var.setViewType(1);
            wr3Var = nt4Var;
        }
        r2 = wr3Var;
        return jz6.h(r2, r2, -1, -2);
    }
}
