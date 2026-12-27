// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eza extends z66 {
    public cya e;
    public final /* synthetic */ t0b f;

    public eza(t0b t0bVar) {
        this.f = t0bVar;
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        super.a(recyclerView, qo9Var);
        qo9Var.a.setPressed(false);
    }

    @Override // z66
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        un9 adapter = recyclerView.getAdapter();
        q0b q0bVar = adapter instanceof q0b ? (q0b) adapter : null;
        if (!l() || q0bVar == null || !q0bVar.M(qo9Var.b())) {
            return z66.m(0, 0);
        }
        pza pzaVar = this.f.b0[0];
        cya cyaVar = pzaVar != null ? pzaVar.h : null;
        this.e = cyaVar;
        if (cyaVar != null) {
            cyaVar.setItemAnimator(pzaVar.d);
        }
        return z66.m(15, 0);
    }

    @Override // z66
    public final boolean l() {
        t0b t0bVar = this.f;
        if (t0bVar.r1) {
            return true;
        }
        yxa yxaVar = t0bVar.P;
        return yxaVar != null && yxaVar.f;
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        gob gobVar;
        ArrayList arrayList;
        un9 adapter = recyclerView.getAdapter();
        q0b q0bVar = adapter instanceof q0b ? (q0b) adapter : null;
        if (q0bVar == null || !q0bVar.M(qo9Var.b()) || !q0bVar.M(qo9Var2.b())) {
            return false;
        }
        int b = qo9Var.b();
        int b2 = qo9Var2.b();
        ArrayList arrayList2 = q0bVar.H;
        if (!q0bVar.h && (gobVar = q0bVar.s) != null && b >= 0 && b < gobVar.i.size() && b2 >= 0 && b2 < q0bVar.s.i.size()) {
            if ((q0bVar.s instanceof aob) || q0bVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < q0bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((hh7) q0bVar.s.i.get(i)).i1()));
                }
            } else {
                arrayList = new ArrayList(q0bVar.s.g);
            }
            if (!q0bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                q0bVar.I = true;
            }
            hh7 hh7Var = (hh7) q0bVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(hh7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(hh7Var.i1()));
            q0bVar.s.C(arrayList, false);
            q0bVar.j(b, b2);
        }
        return true;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        gob gobVar;
        ArrayList arrayList;
        cya cyaVar = this.e;
        if (cyaVar != null && qo9Var != null) {
            cyaVar.j1(false);
        }
        cya cyaVar2 = this.e;
        if (i != 0) {
            if (cyaVar2 != null) {
                cyaVar2.P0(false);
            }
            if (qo9Var != null) {
                qo9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (cyaVar2 != null && (cyaVar2.getAdapter() instanceof q0b)) {
            q0b q0bVar = (q0b) this.e.getAdapter();
            ArrayList arrayList2 = q0bVar.H;
            if (!q0bVar.h && (gobVar = q0bVar.s) != null && q0bVar.I) {
                if (q0bVar.y) {
                    q0bVar.I = false;
                } else {
                    if ((gobVar instanceof aob) || q0bVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < q0bVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((hh7) q0bVar.s.i.get(i2)).i1()));
                        }
                    } else {
                        arrayList = gobVar.g;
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
                        q0bVar.s.C(arrayList, true);
                    }
                    q0bVar.I = false;
                }
            }
        }
        cya cyaVar3 = this.e;
        if (cyaVar3 != null) {
            cyaVar3.setItemAnimator(null);
        }
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
    }
}
