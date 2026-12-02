// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pma extends kx5 {
    public jla e;
    public final /* synthetic */ foa f;

    public pma(foa foaVar) {
        this.f = foaVar;
    }

    @Override // kx5
    public final void a(RecyclerView recyclerView, zc9 zc9Var) {
        super.a(recyclerView, zc9Var);
        zc9Var.a.setPressed(false);
    }

    @Override // kx5
    public final int f(RecyclerView recyclerView, zc9 zc9Var) {
        cc9 adapter = recyclerView.getAdapter();
        coa coaVar = adapter instanceof coa ? (coa) adapter : null;
        if (!l() || coaVar == null || !coaVar.M(zc9Var.b())) {
            return kx5.m(0, 0);
        }
        zma zmaVar = this.f.n0[0];
        jla jlaVar = zmaVar != null ? zmaVar.h : null;
        this.e = jlaVar;
        if (jlaVar != null) {
            jlaVar.setItemAnimator(zmaVar.d);
        }
        return kx5.m(15, 0);
    }

    @Override // kx5
    public final boolean l() {
        foa foaVar = this.f;
        if (foaVar.F1) {
            return true;
        }
        fla flaVar = foaVar.c0;
        return flaVar != null && flaVar.f;
    }

    @Override // kx5
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        xab xabVar;
        ArrayList arrayList;
        cc9 adapter = recyclerView.getAdapter();
        coa coaVar = adapter instanceof coa ? (coa) adapter : null;
        if (coaVar == null || !coaVar.M(zc9Var.b()) || !coaVar.M(zc9Var2.b())) {
            return false;
        }
        int b = zc9Var.b();
        int b2 = zc9Var2.b();
        ArrayList arrayList2 = coaVar.E;
        if (!coaVar.h && (xabVar = coaVar.s) != null && b >= 0 && b < xabVar.i.size() && b2 >= 0 && b2 < coaVar.s.i.size()) {
            if ((coaVar.s instanceof rab) || coaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < coaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((z77) coaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(coaVar.s.g);
            }
            if (!coaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                coaVar.F = true;
            }
            z77 z77Var = (z77) coaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(z77Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(z77Var.e1()));
            coaVar.s.C(arrayList, false);
            coaVar.j(b, b2);
        }
        return true;
    }

    @Override // kx5
    public final void q(zc9 zc9Var, int i) {
        xab xabVar;
        ArrayList arrayList;
        jla jlaVar = this.e;
        if (jlaVar != null && zc9Var != null) {
            jlaVar.i1(false);
        }
        jla jlaVar2 = this.e;
        if (i != 0) {
            if (jlaVar2 != null) {
                jlaVar2.M0(false);
            }
            if (zc9Var != null) {
                zc9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (jlaVar2 != null && (jlaVar2.getAdapter() instanceof coa)) {
            coa coaVar = (coa) this.e.getAdapter();
            ArrayList arrayList2 = coaVar.E;
            if (!coaVar.h && (xabVar = coaVar.s) != null && coaVar.F) {
                if ((xabVar instanceof rab) || coaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < coaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((z77) coaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = xabVar.g;
                }
                boolean z = arrayList2.size() != arrayList.size();
                if (!z) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        if (arrayList2.get(i3) != arrayList.get(i3)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                }
                if (z) {
                    coaVar.s.C(arrayList, true);
                }
                coaVar.F = false;
            }
        }
        jla jlaVar3 = this.e;
        if (jlaVar3 != null) {
            jlaVar3.setItemAnimator(null);
        }
    }

    @Override // kx5
    public final void r(zc9 zc9Var) {
    }
}
