// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kka extends ew5 {
    public eja e;
    public final /* synthetic */ zla f;

    public kka(zla zlaVar) {
        this.f = zlaVar;
    }

    @Override // ew5
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override // ew5
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        aa9 adapter = recyclerView.getAdapter();
        wla wlaVar = adapter instanceof wla ? (wla) adapter : null;
        if (!l() || wlaVar == null || !wlaVar.M(xa9Var.b())) {
            return ew5.m(0, 0);
        }
        uka ukaVar = this.f.n0[0];
        eja ejaVar = ukaVar != null ? ukaVar.h : null;
        this.e = ejaVar;
        if (ejaVar != null) {
            ejaVar.setItemAnimator(ukaVar.d);
        }
        return ew5.m(15, 0);
    }

    @Override // ew5
    public final boolean l() {
        zla zlaVar = this.f;
        if (zlaVar.F1) {
            return true;
        }
        aja ajaVar = zlaVar.c0;
        return ajaVar != null && ajaVar.f;
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        s8b s8bVar;
        ArrayList arrayList;
        aa9 adapter = recyclerView.getAdapter();
        wla wlaVar = adapter instanceof wla ? (wla) adapter : null;
        if (wlaVar == null || !wlaVar.M(xa9Var.b()) || !wlaVar.M(xa9Var2.b())) {
            return false;
        }
        int b = xa9Var.b();
        int b2 = xa9Var2.b();
        ArrayList arrayList2 = wlaVar.E;
        if (!wlaVar.h && (s8bVar = wlaVar.s) != null && b >= 0 && b < s8bVar.i.size() && b2 >= 0 && b2 < wlaVar.s.i.size()) {
            if ((wlaVar.s instanceof m8b) || wlaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < wlaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((s67) wlaVar.s.i.get(i)).e1()));
                }
            } else {
                arrayList = new ArrayList(wlaVar.s.g);
            }
            if (!wlaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                wlaVar.F = true;
            }
            s67 s67Var = (s67) wlaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(s67Var.e1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(s67Var.e1()));
            wlaVar.s.C(arrayList, false);
            wlaVar.j(b, b2);
        }
        return true;
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        s8b s8bVar;
        ArrayList arrayList;
        eja ejaVar = this.e;
        if (ejaVar != null && xa9Var != null) {
            ejaVar.g1(false);
        }
        eja ejaVar2 = this.e;
        if (i != 0) {
            if (ejaVar2 != null) {
                ejaVar2.K0(false);
            }
            if (xa9Var != null) {
                xa9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (ejaVar2 != null && (ejaVar2.getAdapter() instanceof wla)) {
            wla wlaVar = (wla) this.e.getAdapter();
            ArrayList arrayList2 = wlaVar.E;
            if (!wlaVar.h && (s8bVar = wlaVar.s) != null && wlaVar.F) {
                if ((s8bVar instanceof m8b) || wlaVar.n > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < wlaVar.s.i.size(); i2++) {
                        arrayList.add(Integer.valueOf(((s67) wlaVar.s.i.get(i2)).e1()));
                    }
                } else {
                    arrayList = s8bVar.g;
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
                    wlaVar.s.C(arrayList, true);
                }
                wlaVar.F = false;
            }
        }
        eja ejaVar3 = this.e;
        if (ejaVar3 != null) {
            ejaVar3.setItemAnimator(null);
        }
    }

    @Override // ew5
    public final void r(xa9 xa9Var) {
    }
}
