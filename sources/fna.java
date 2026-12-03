// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fna extends gy5 {
    public zla e;
    public final /* synthetic */ uoa f;

    public fna(uoa uoaVar) {
        this.f = uoaVar;
    }

    @Override // gy5
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override // gy5
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        sc9 adapter = recyclerView.getAdapter();
        roa roaVar = adapter instanceof roa ? (roa) adapter : null;
        if (!l() || roaVar == null || !roaVar.M(pd9Var.b())) {
            return gy5.m(0, 0);
        }
        pna pnaVar = this.f.n0[0];
        zla zlaVar = pnaVar != null ? pnaVar.h : null;
        this.e = zlaVar;
        if (zlaVar != null) {
            zlaVar.setItemAnimator(pnaVar.d);
        }
        return gy5.m(15, 0);
    }

    @Override // gy5
    public final boolean l() {
        uoa uoaVar = this.f;
        if (uoaVar.F1) {
            return true;
        }
        vla vlaVar = uoaVar.c0;
        return vlaVar != null && vlaVar.f;
    }

    @Override // gy5
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        qbb qbbVar;
        ArrayList arrayList;
        sc9 adapter = recyclerView.getAdapter();
        roa roaVar = adapter instanceof roa ? (roa) adapter : null;
        if (roaVar == null || !roaVar.M(pd9Var.b()) || !roaVar.M(pd9Var2.b())) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        ArrayList arrayList2 = roaVar.E;
        if (!roaVar.h && (qbbVar = roaVar.s) != null && b >= 0 && b < qbbVar.i.size() && b2 >= 0 && b2 < roaVar.s.i.size()) {
            if ((roaVar.s instanceof kbb) || roaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < roaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((u87) roaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(roaVar.s.g);
            }
            if (!roaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                roaVar.F = true;
            }
            u87 u87Var = (u87) roaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(u87Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(u87Var.f1()));
            roaVar.s.C(arrayList, false);
            roaVar.j(b, b2);
        }
        return true;
    }

    @Override // gy5
    public final void q(pd9 pd9Var, int i) {
        qbb qbbVar;
        ArrayList arrayList;
        zla zlaVar = this.e;
        if (zlaVar != null && pd9Var != null) {
            zlaVar.i1(false);
        }
        zla zlaVar2 = this.e;
        if (i != 0) {
            if (zlaVar2 != null) {
                zlaVar2.M0(false);
            }
            if (pd9Var != null) {
                pd9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (zlaVar2 != null && (zlaVar2.getAdapter() instanceof roa)) {
            roa roaVar = (roa) this.e.getAdapter();
            ArrayList arrayList2 = roaVar.E;
            if (!roaVar.h && (qbbVar = roaVar.s) != null && roaVar.F) {
                if (roaVar.y) {
                    roaVar.F = false;
                } else {
                    if ((qbbVar instanceof kbb) || roaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < roaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((u87) roaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = qbbVar.g;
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
                        roaVar.s.C(arrayList, true);
                    }
                    roaVar.F = false;
                }
            }
        }
        zla zlaVar3 = this.e;
        if (zlaVar3 != null) {
            zlaVar3.setItemAnimator(null);
        }
    }

    @Override // gy5
    public final void r(pd9 pd9Var) {
    }
}
