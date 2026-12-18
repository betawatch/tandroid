// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class io4 extends an9 {
    public final /* synthetic */ po4 c;

    public io4(po4 po4Var) {
        this.c = po4Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        po4 po4Var = this.c;
        ArrayList arrayList = po4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!po4Var.R ? 1 : 0);
    }

    @Override // gn9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        if (co9Var.f == 0) {
            yk3 yk3Var = (yk3) co9Var.a;
            po4 po4Var = this.c;
            ug7 ug7Var = (ug7) po4Var.f.get(i);
            yk3Var.R = po4Var.t0;
            yk3Var.c0(ug7.B0(ug7Var.k), ug7Var, ug7Var.k.date, false, false);
            yk3Var.v2 = i != b() - 1;
            yk3Var.getViewTreeObserver().addOnPreDrawListener(new h62(this, yk3Var, ug7Var, yk3Var.getMessage() != null && yk3Var.getMessage().f1() == ug7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [og5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [js4] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        uq3 uq3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            uq3Var = new uq3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new og5(viewGroup.getContext(), null);
                r2.setText(on6.M0(2131745360, null));
                return ny6.g(r2, r2, -1, -2);
            }
            ?? js4Var = new js4(viewGroup.getContext(), null);
            js4Var.setIsSingleCell(true);
            js4Var.setViewType(1);
            uq3Var = js4Var;
        }
        r2 = uq3Var;
        return ny6.g(r2, r2, -1, -2);
    }
}
