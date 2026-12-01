// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pma extends lx5 {
    public jla e;
    public final /* synthetic */ eoa f;

    public pma(eoa eoaVar) {
        this.f = eoaVar;
    }

    @Override // lx5
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        super.a(recyclerView, yc9Var);
        yc9Var.a.setPressed(false);
    }

    @Override // lx5
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        bc9 adapter = recyclerView.getAdapter();
        boa boaVar = adapter instanceof boa ? (boa) adapter : null;
        if (!l() || boaVar == null || !boaVar.M(yc9Var.b())) {
            return lx5.m(0, 0);
        }
        zma zmaVar = this.f.n0[0];
        jla jlaVar = zmaVar != null ? zmaVar.h : null;
        this.e = jlaVar;
        if (jlaVar != null) {
            jlaVar.setItemAnimator(zmaVar.d);
        }
        return lx5.m(15, 0);
    }

    @Override // lx5
    public final boolean l() {
        eoa eoaVar = this.f;
        if (eoaVar.F1) {
            return true;
        }
        fla flaVar = eoaVar.c0;
        return flaVar != null && flaVar.f;
    }

    @Override // lx5
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        wab wabVar;
        ArrayList arrayList;
        bc9 adapter = recyclerView.getAdapter();
        boa boaVar = adapter instanceof boa ? (boa) adapter : null;
        if (boaVar == null || !boaVar.M(yc9Var.b()) || !boaVar.M(yc9Var2.b())) {
            return false;
        }
        int b = yc9Var.b();
        int b2 = yc9Var2.b();
        ArrayList arrayList2 = boaVar.E;
        if (!boaVar.h && (wabVar = boaVar.s) != null && b >= 0 && b < wabVar.i.size() && b2 >= 0 && b2 < boaVar.s.i.size()) {
            if ((boaVar.s instanceof qab) || boaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < boaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((a87) boaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(boaVar.s.g);
            }
            if (!boaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                boaVar.F = true;
            }
            a87 a87Var = (a87) boaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(a87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(a87Var.e1()));
            boaVar.s.C(arrayList, false);
            boaVar.j(b, b2);
        }
        return true;
    }

    @Override // lx5
    public final void q(yc9 yc9Var, int i) {
        wab wabVar;
        ArrayList arrayList;
        jla jlaVar = this.e;
        if (jlaVar != null && yc9Var != null) {
            jlaVar.i1(false);
        }
        jla jlaVar2 = this.e;
        if (i != 0) {
            if (jlaVar2 != null) {
                jlaVar2.M0(false);
            }
            if (yc9Var != null) {
                yc9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (jlaVar2 != null && (jlaVar2.getAdapter() instanceof boa)) {
            boa boaVar = (boa) this.e.getAdapter();
            ArrayList arrayList2 = boaVar.E;
            if (!boaVar.h && (wabVar = boaVar.s) != null && boaVar.F) {
                if ((wabVar instanceof qab) || boaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < boaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((a87) boaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = wabVar.g;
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
                    boaVar.s.C(arrayList, true);
                }
                boaVar.F = false;
            }
        }
        jla jlaVar3 = this.e;
        if (jlaVar3 != null) {
            jlaVar3.setItemAnimator(null);
        }
    }

    @Override // lx5
    public final void r(yc9 yc9Var) {
    }
}
