// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lza extends g76 {
    public kya e;
    public final /* synthetic */ a1b f;

    public lza(a1b a1bVar) {
        this.f = a1bVar;
    }

    @Override // g76
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override // g76
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        zn9 adapter = recyclerView.getAdapter();
        x0b x0bVar = adapter instanceof x0b ? (x0b) adapter : null;
        if (!l() || x0bVar == null || !x0bVar.M(vo9Var.b())) {
            return g76.m(0, 0);
        }
        wza wzaVar = this.f.b0[0];
        kya kyaVar = wzaVar != null ? wzaVar.h : null;
        this.e = kyaVar;
        if (kyaVar != null) {
            kyaVar.setItemAnimator(wzaVar.d);
        }
        return g76.m(15, 0);
    }

    @Override // g76
    public final boolean l() {
        a1b a1bVar = this.f;
        if (a1bVar.r1) {
            return true;
        }
        gya gyaVar = a1bVar.P;
        return gyaVar != null && gyaVar.f;
    }

    @Override // g76
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        nob nobVar;
        ArrayList arrayList;
        zn9 adapter = recyclerView.getAdapter();
        x0b x0bVar = adapter instanceof x0b ? (x0b) adapter : null;
        if (x0bVar == null || !x0bVar.M(vo9Var.b()) || !x0bVar.M(vo9Var2.b())) {
            return false;
        }
        int b = vo9Var.b();
        int b2 = vo9Var2.b();
        ArrayList arrayList2 = x0bVar.H;
        if (!x0bVar.h && (nobVar = x0bVar.s) != null && b >= 0 && b < nobVar.i.size() && b2 >= 0 && b2 < x0bVar.s.i.size()) {
            if ((x0bVar.s instanceof hob) || x0bVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < x0bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((qh7) x0bVar.s.i.get(i)).i1()));
                }
            } else {
                arrayList = new ArrayList(x0bVar.s.g);
            }
            if (!x0bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                x0bVar.I = true;
            }
            qh7 qh7Var = (qh7) x0bVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(qh7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(qh7Var.i1()));
            x0bVar.s.C(arrayList, false);
            x0bVar.j(b, b2);
        }
        return true;
    }

    @Override // g76
    public final void q(vo9 vo9Var, int i) {
        nob nobVar;
        ArrayList arrayList;
        kya kyaVar = this.e;
        if (kyaVar != null && vo9Var != null) {
            kyaVar.j1(false);
        }
        kya kyaVar2 = this.e;
        if (i != 0) {
            if (kyaVar2 != null) {
                kyaVar2.P0(false);
            }
            if (vo9Var != null) {
                vo9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (kyaVar2 != null && (kyaVar2.getAdapter() instanceof x0b)) {
            x0b x0bVar = (x0b) this.e.getAdapter();
            ArrayList arrayList2 = x0bVar.H;
            if (!x0bVar.h && (nobVar = x0bVar.s) != null && x0bVar.I) {
                if (x0bVar.y) {
                    x0bVar.I = false;
                } else {
                    if ((nobVar instanceof hob) || x0bVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < x0bVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((qh7) x0bVar.s.i.get(i2)).i1()));
                        }
                    } else {
                        arrayList = nobVar.g;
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
                        x0bVar.s.C(arrayList, true);
                    }
                    x0bVar.I = false;
                }
            }
        }
        kya kyaVar3 = this.e;
        if (kyaVar3 != null) {
            kyaVar3.setItemAnimator(null);
        }
    }

    @Override // g76
    public final void r(vo9 vo9Var) {
    }
}
