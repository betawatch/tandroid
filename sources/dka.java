// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dka extends jv5 {
    public xia e;
    public final /* synthetic */ sla f;

    public dka(sla slaVar) {
        this.f = slaVar;
    }

    @Override // jv5
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        super.a(recyclerView, na9Var);
        na9Var.a.setPressed(false);
    }

    @Override // jv5
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        r99 adapter = recyclerView.getAdapter();
        pla plaVar = adapter instanceof pla ? (pla) adapter : null;
        if (!l() || plaVar == null || !plaVar.M(na9Var.b())) {
            return jv5.m(0, 0);
        }
        nka nkaVar = this.f.n0[0];
        xia xiaVar = nkaVar != null ? nkaVar.h : null;
        this.e = xiaVar;
        if (xiaVar != null) {
            xiaVar.setItemAnimator(nkaVar.d);
        }
        return jv5.m(15, 0);
    }

    @Override // jv5
    public final boolean l() {
        sla slaVar = this.f;
        if (slaVar.F1) {
            return true;
        }
        tia tiaVar = slaVar.c0;
        return tiaVar != null && tiaVar.f;
    }

    @Override // jv5
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        l8b l8bVar;
        ArrayList arrayList;
        r99 adapter = recyclerView.getAdapter();
        pla plaVar = adapter instanceof pla ? (pla) adapter : null;
        if (plaVar == null || !plaVar.M(na9Var.b()) || !plaVar.M(na9Var2.b())) {
            return false;
        }
        int b = na9Var.b();
        int b2 = na9Var2.b();
        ArrayList arrayList2 = plaVar.E;
        if (!plaVar.h && (l8bVar = plaVar.s) != null && b >= 0 && b < l8bVar.i.size() && b2 >= 0 && b2 < plaVar.s.i.size()) {
            if ((plaVar.s instanceof f8b) || plaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < plaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((y57) plaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(plaVar.s.g);
            }
            if (!plaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                plaVar.F = true;
            }
            y57 y57Var = (y57) plaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(y57Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(y57Var.e1()));
            plaVar.s.C(arrayList, false);
            plaVar.j(b, b2);
        }
        return true;
    }

    @Override // jv5
    public final void q(na9 na9Var, int i) {
        l8b l8bVar;
        ArrayList arrayList;
        xia xiaVar = this.e;
        if (xiaVar != null && na9Var != null) {
            xiaVar.h1(false);
        }
        xia xiaVar2 = this.e;
        if (i != 0) {
            if (xiaVar2 != null) {
                xiaVar2.L0(false);
            }
            if (na9Var != null) {
                na9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (xiaVar2 != null && (xiaVar2.getAdapter() instanceof pla)) {
            pla plaVar = (pla) this.e.getAdapter();
            ArrayList arrayList2 = plaVar.E;
            if (!plaVar.h && (l8bVar = plaVar.s) != null && plaVar.F) {
                if ((l8bVar instanceof f8b) || plaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < plaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((y57) plaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = l8bVar.g;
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
                    plaVar.s.C(arrayList, true);
                }
                plaVar.F = false;
            }
        }
        xia xiaVar3 = this.e;
        if (xiaVar3 != null) {
            xiaVar3.setItemAnimator(null);
        }
    }

    @Override // jv5
    public final void r(na9 na9Var) {
    }
}
