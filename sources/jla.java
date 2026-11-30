// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jla extends mw5 {
    public dka e;
    public final /* synthetic */ yma f;

    public jla(yma ymaVar) {
        this.f = ymaVar;
    }

    @Override // mw5
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override // mw5
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        xa9 adapter = recyclerView.getAdapter();
        vma vmaVar = adapter instanceof vma ? (vma) adapter : null;
        if (!l() || vmaVar == null || !vmaVar.M(ub9Var.b())) {
            return mw5.m(0, 0);
        }
        tla tlaVar = this.f.n0[0];
        dka dkaVar = tlaVar != null ? tlaVar.h : null;
        this.e = dkaVar;
        if (dkaVar != null) {
            dkaVar.setItemAnimator(tlaVar.d);
        }
        return mw5.m(15, 0);
    }

    @Override // mw5
    public final boolean l() {
        yma ymaVar = this.f;
        if (ymaVar.F1) {
            return true;
        }
        zja zjaVar = ymaVar.c0;
        return zjaVar != null && zjaVar.f;
    }

    @Override // mw5
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        s9b s9bVar;
        ArrayList arrayList;
        xa9 adapter = recyclerView.getAdapter();
        vma vmaVar = adapter instanceof vma ? (vma) adapter : null;
        if (vmaVar == null || !vmaVar.M(ub9Var.b()) || !vmaVar.M(ub9Var2.b())) {
            return false;
        }
        int b = ub9Var.b();
        int b2 = ub9Var2.b();
        ArrayList arrayList2 = vmaVar.E;
        if (!vmaVar.h && (s9bVar = vmaVar.s) != null && b >= 0 && b < s9bVar.i.size() && b2 >= 0 && b2 < vmaVar.s.i.size()) {
            if ((vmaVar.s instanceof m9b) || vmaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < vmaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((a77) vmaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(vmaVar.s.g);
            }
            if (!vmaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                vmaVar.F = true;
            }
            a77 a77Var = (a77) vmaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(a77Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(a77Var.e1()));
            vmaVar.s.C(arrayList, false);
            vmaVar.j(b, b2);
        }
        return true;
    }

    @Override // mw5
    public final void q(ub9 ub9Var, int i) {
        s9b s9bVar;
        ArrayList arrayList;
        dka dkaVar = this.e;
        if (dkaVar != null && ub9Var != null) {
            dkaVar.h1(false);
        }
        dka dkaVar2 = this.e;
        if (i != 0) {
            if (dkaVar2 != null) {
                dkaVar2.L0(false);
            }
            if (ub9Var != null) {
                ub9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (dkaVar2 != null && (dkaVar2.getAdapter() instanceof vma)) {
            vma vmaVar = (vma) this.e.getAdapter();
            ArrayList arrayList2 = vmaVar.E;
            if (!vmaVar.h && (s9bVar = vmaVar.s) != null && vmaVar.F) {
                if ((s9bVar instanceof m9b) || vmaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < vmaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((a77) vmaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = s9bVar.g;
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
                    vmaVar.s.C(arrayList, true);
                }
                vmaVar.F = false;
            }
        }
        dka dkaVar3 = this.e;
        if (dkaVar3 != null) {
            dkaVar3.setItemAnimator(null);
        }
    }

    @Override // mw5
    public final void r(ub9 ub9Var) {
    }
}
