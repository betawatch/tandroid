// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uya extends b66 {
    public txa e;
    public final /* synthetic */ m0b f;

    public uya(m0b m0bVar) {
        this.f = m0bVar;
    }

    @Override // b66
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        super.a(recyclerView, co9Var);
        co9Var.a.setPressed(false);
    }

    @Override // b66
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        gn9 adapter = recyclerView.getAdapter();
        j0b j0bVar = adapter instanceof j0b ? (j0b) adapter : null;
        if (!l() || j0bVar == null || !j0bVar.M(co9Var.b())) {
            return b66.m(0, 0);
        }
        hza hzaVar = this.f.b0[0];
        txa txaVar = hzaVar != null ? hzaVar.h : null;
        this.e = txaVar;
        if (txaVar != null) {
            txaVar.setItemAnimator(hzaVar.d);
        }
        return b66.m(15, 0);
    }

    @Override // b66
    public final boolean l() {
        m0b m0bVar = this.f;
        if (m0bVar.p1) {
            return true;
        }
        pxa pxaVar = m0bVar.P;
        return pxaVar != null && pxaVar.f;
    }

    @Override // b66
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        onb onbVar;
        ArrayList arrayList;
        gn9 adapter = recyclerView.getAdapter();
        j0b j0bVar = adapter instanceof j0b ? (j0b) adapter : null;
        if (j0bVar == null || !j0bVar.M(co9Var.b()) || !j0bVar.M(co9Var2.b())) {
            return false;
        }
        int b = co9Var.b();
        int b2 = co9Var2.b();
        ArrayList arrayList2 = j0bVar.H;
        if (!j0bVar.h && (onbVar = j0bVar.s) != null && b >= 0 && b < onbVar.i.size() && b2 >= 0 && b2 < j0bVar.s.i.size()) {
            if ((j0bVar.s instanceof inb) || j0bVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < j0bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((ug7) j0bVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(j0bVar.s.g);
            }
            if (!j0bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                j0bVar.I = true;
            }
            ug7 ug7Var = (ug7) j0bVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(ug7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(ug7Var.f1()));
            j0bVar.s.C(arrayList, false);
            j0bVar.j(b, b2);
        }
        return true;
    }

    @Override // b66
    public final void q(co9 co9Var, int i) {
        onb onbVar;
        ArrayList arrayList;
        txa txaVar = this.e;
        if (txaVar != null && co9Var != null) {
            txaVar.i1(false);
        }
        txa txaVar2 = this.e;
        if (i != 0) {
            if (txaVar2 != null) {
                txaVar2.O0(false);
            }
            if (co9Var != null) {
                co9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (txaVar2 != null && (txaVar2.getAdapter() instanceof j0b)) {
            j0b j0bVar = (j0b) this.e.getAdapter();
            ArrayList arrayList2 = j0bVar.H;
            if (!j0bVar.h && (onbVar = j0bVar.s) != null && j0bVar.I) {
                if (j0bVar.y) {
                    j0bVar.I = false;
                } else {
                    if ((onbVar instanceof inb) || j0bVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < j0bVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((ug7) j0bVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = onbVar.g;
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
                        j0bVar.s.C(arrayList, true);
                    }
                    j0bVar.I = false;
                }
            }
        }
        txa txaVar3 = this.e;
        if (txaVar3 != null) {
            txaVar3.setItemAnimator(null);
        }
    }

    @Override // b66
    public final void r(co9 co9Var) {
    }
}
