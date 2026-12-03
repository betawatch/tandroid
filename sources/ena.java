// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ena extends fy5 {
    public yla e;
    public final /* synthetic */ uoa f;

    public ena(uoa uoaVar) {
        this.f = uoaVar;
    }

    @Override // fy5
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override // fy5
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        sc9 adapter = recyclerView.getAdapter();
        roa roaVar = adapter instanceof roa ? (roa) adapter : null;
        if (!l() || roaVar == null || !roaVar.M(pd9Var.b())) {
            return fy5.m(0, 0);
        }
        ona onaVar = this.f.n0[0];
        yla ylaVar = onaVar != null ? onaVar.h : null;
        this.e = ylaVar;
        if (ylaVar != null) {
            ylaVar.setItemAnimator(onaVar.d);
        }
        return fy5.m(15, 0);
    }

    @Override // fy5
    public final boolean l() {
        uoa uoaVar = this.f;
        if (uoaVar.F1) {
            return true;
        }
        ula ulaVar = uoaVar.c0;
        return ulaVar != null && ulaVar.f;
    }

    @Override // fy5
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
                    arrayList.add(Integer.valueOf(((t87) roaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(roaVar.s.g);
            }
            if (!roaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                roaVar.F = true;
            }
            t87 t87Var = (t87) roaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(t87Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(t87Var.e1()));
            roaVar.s.C(arrayList, false);
            roaVar.j(b, b2);
        }
        return true;
    }

    @Override // fy5
    public final void q(pd9 pd9Var, int i) {
        qbb qbbVar;
        ArrayList arrayList;
        yla ylaVar = this.e;
        if (ylaVar != null && pd9Var != null) {
            ylaVar.i1(false);
        }
        yla ylaVar2 = this.e;
        if (i != 0) {
            if (ylaVar2 != null) {
                ylaVar2.M0(false);
            }
            if (pd9Var != null) {
                pd9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (ylaVar2 != null && (ylaVar2.getAdapter() instanceof roa)) {
            roa roaVar = (roa) this.e.getAdapter();
            ArrayList arrayList2 = roaVar.E;
            if (!roaVar.h && (qbbVar = roaVar.s) != null && roaVar.F) {
                if ((qbbVar instanceof kbb) || roaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < roaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((t87) roaVar.s.i.get(i2)).e1()));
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
        yla ylaVar3 = this.e;
        if (ylaVar3 != null) {
            ylaVar3.setItemAnimator(null);
        }
    }

    @Override // fy5
    public final void r(pd9 pd9Var) {
    }
}
