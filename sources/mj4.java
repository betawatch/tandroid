// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mj4 extends kc9 {
    public final /* synthetic */ tj4 c;

    public mj4(tj4 tj4Var) {
        this.c = tj4Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        tj4 tj4Var = this.c;
        ArrayList arrayList = tj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!tj4Var.O ? 1 : 0);
    }

    @Override // rc9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 0) {
            mh3 mh3Var = (mh3) od9Var.a;
            tj4 tj4Var = this.c;
            s87 s87Var = (s87) tj4Var.f.get(i);
            mh3Var.P = tj4Var.q0;
            mh3Var.f0(s87.B0(s87Var.k), s87Var, s87Var.k.date, false, false);
            mh3Var.t2 = i != b() - 1;
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, s87Var, mh3Var.getMessage() != null && mh3Var.getMessage().e1() == s87Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [g95] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kn4] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i == 0) {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new g95(viewGroup.getContext(), null);
                r2.setText(of6.M0(2131745471, null));
                return my6.h(r2, r2, -1, -2);
            }
            ?? kn4Var = new kn4(viewGroup.getContext(), null);
            kn4Var.setIsSingleCell(true);
            kn4Var.setViewType(1);
            kn3Var = kn4Var;
        }
        r2 = kn3Var;
        return my6.h(r2, r2, -1, -2);
    }
}
