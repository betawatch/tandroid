// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dna extends ey5 {
    public xla e;
    public final /* synthetic */ toa f;

    public dna(toa toaVar) {
        this.f = toaVar;
    }

    @Override // ey5
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        super.a(recyclerView, od9Var);
        od9Var.a.setPressed(false);
    }

    @Override // ey5
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        rc9 adapter = recyclerView.getAdapter();
        qoa qoaVar = adapter instanceof qoa ? (qoa) adapter : null;
        if (!l() || qoaVar == null || !qoaVar.M(od9Var.b())) {
            return ey5.m(0, 0);
        }
        nna nnaVar = this.f.n0[0];
        xla xlaVar = nnaVar != null ? nnaVar.h : null;
        this.e = xlaVar;
        if (xlaVar != null) {
            xlaVar.setItemAnimator(nnaVar.d);
        }
        return ey5.m(15, 0);
    }

    @Override // ey5
    public final boolean l() {
        toa toaVar = this.f;
        if (toaVar.F1) {
            return true;
        }
        tla tlaVar = toaVar.c0;
        return tlaVar != null && tlaVar.f;
    }

    @Override // ey5
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        pbb pbbVar;
        ArrayList arrayList;
        rc9 adapter = recyclerView.getAdapter();
        qoa qoaVar = adapter instanceof qoa ? (qoa) adapter : null;
        if (qoaVar == null || !qoaVar.M(od9Var.b()) || !qoaVar.M(od9Var2.b())) {
            return false;
        }
        int b = od9Var.b();
        int b2 = od9Var2.b();
        ArrayList arrayList2 = qoaVar.E;
        if (!qoaVar.h && (pbbVar = qoaVar.s) != null && b >= 0 && b < pbbVar.i.size() && b2 >= 0 && b2 < qoaVar.s.i.size()) {
            if ((qoaVar.s instanceof jbb) || qoaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < qoaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((s87) qoaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(qoaVar.s.g);
            }
            if (!qoaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                qoaVar.F = true;
            }
            s87 s87Var = (s87) qoaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(s87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(s87Var.e1()));
            qoaVar.s.C(arrayList, false);
            qoaVar.j(b, b2);
        }
        return true;
    }

    @Override // ey5
    public final void q(od9 od9Var, int i) {
        pbb pbbVar;
        ArrayList arrayList;
        xla xlaVar = this.e;
        if (xlaVar != null && od9Var != null) {
            xlaVar.i1(false);
        }
        xla xlaVar2 = this.e;
        if (i != 0) {
            if (xlaVar2 != null) {
                xlaVar2.M0(false);
            }
            if (od9Var != null) {
                od9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (xlaVar2 != null && (xlaVar2.getAdapter() instanceof qoa)) {
            qoa qoaVar = (qoa) this.e.getAdapter();
            ArrayList arrayList2 = qoaVar.E;
            if (!qoaVar.h && (pbbVar = qoaVar.s) != null && qoaVar.F) {
                if ((pbbVar instanceof jbb) || qoaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < qoaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((s87) qoaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = pbbVar.g;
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
                    qoaVar.s.C(arrayList, true);
                }
                qoaVar.F = false;
            }
        }
        xla xlaVar3 = this.e;
        if (xlaVar3 != null) {
            xlaVar3.setItemAnimator(null);
        }
    }

    @Override // ey5
    public final void r(od9 od9Var) {
    }
}
