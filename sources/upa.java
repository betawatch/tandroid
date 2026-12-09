// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class upa extends zz5 {
    public ooa e;
    public final /* synthetic */ kra f;

    public upa(kra kraVar) {
        this.f = kraVar;
    }

    @Override // zz5
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        super.a(recyclerView, ig9Var);
        ig9Var.a.setPressed(false);
    }

    @Override // zz5
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        mf9 adapter = recyclerView.getAdapter();
        hra hraVar = adapter instanceof hra ? (hra) adapter : null;
        if (!l() || hraVar == null || !hraVar.L(ig9Var.b())) {
            return zz5.m(0, 0);
        }
        eqa eqaVar = this.f.n0[0];
        ooa ooaVar = eqaVar != null ? eqaVar.h : null;
        this.e = ooaVar;
        if (ooaVar != null) {
            ooaVar.setItemAnimator(eqaVar.d);
        }
        return zz5.m(15, 0);
    }

    @Override // zz5
    public final boolean l() {
        kra kraVar = this.f;
        if (kraVar.F1) {
            return true;
        }
        koa koaVar = kraVar.c0;
        return koaVar != null && koaVar.f;
    }

    @Override // zz5
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        keb kebVar;
        ArrayList arrayList;
        mf9 adapter = recyclerView.getAdapter();
        hra hraVar = adapter instanceof hra ? (hra) adapter : null;
        if (hraVar == null || !hraVar.L(ig9Var.b()) || !hraVar.L(ig9Var2.b())) {
            return false;
        }
        int b = ig9Var.b();
        int b2 = ig9Var2.b();
        ArrayList arrayList2 = hraVar.E;
        if (!hraVar.h && (kebVar = hraVar.s) != null && b >= 0 && b < kebVar.i.size() && b2 >= 0 && b2 < hraVar.s.i.size()) {
            if ((hraVar.s instanceof eeb) || hraVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < hraVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((pa7) hraVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(hraVar.s.g);
            }
            if (!hraVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                hraVar.F = true;
            }
            pa7 pa7Var = (pa7) hraVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(pa7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(pa7Var.f1()));
            hraVar.s.C(arrayList, false);
            hraVar.j(b, b2);
        }
        return true;
    }

    @Override // zz5
    public final void q(ig9 ig9Var, int i) {
        keb kebVar;
        ArrayList arrayList;
        ooa ooaVar = this.e;
        if (ooaVar != null && ig9Var != null) {
            ooaVar.i1(false);
        }
        ooa ooaVar2 = this.e;
        if (i != 0) {
            if (ooaVar2 != null) {
                ooaVar2.N0(false);
            }
            if (ig9Var != null) {
                ig9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (ooaVar2 != null && (ooaVar2.getAdapter() instanceof hra)) {
            hra hraVar = (hra) this.e.getAdapter();
            ArrayList arrayList2 = hraVar.E;
            if (!hraVar.h && (kebVar = hraVar.s) != null && hraVar.F) {
                if (hraVar.y) {
                    hraVar.F = false;
                } else {
                    if ((kebVar instanceof eeb) || hraVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < hraVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((pa7) hraVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = kebVar.g;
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
                        hraVar.s.C(arrayList, true);
                    }
                    hraVar.F = false;
                }
            }
        }
        ooa ooaVar3 = this.e;
        if (ooaVar3 != null) {
            ooaVar3.setItemAnimator(null);
        }
    }

    @Override // zz5
    public final void r(ig9 ig9Var) {
    }
}
