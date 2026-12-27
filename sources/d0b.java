// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d0b extends b76 {
    public bza e;
    public final /* synthetic */ s1b f;

    public d0b(s1b s1bVar) {
        this.f = s1bVar;
    }

    @Override // b76
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        super.a(recyclerView, pp9Var);
        pp9Var.a.setPressed(false);
    }

    @Override // b76
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        to9 adapter = recyclerView.getAdapter();
        p1b p1bVar = adapter instanceof p1b ? (p1b) adapter : null;
        if (!l() || p1bVar == null || !p1bVar.M(pp9Var.b())) {
            return b76.m(0, 0);
        }
        o0b o0bVar = this.f.b0[0];
        bza bzaVar = o0bVar != null ? o0bVar.h : null;
        this.e = bzaVar;
        if (bzaVar != null) {
            bzaVar.setItemAnimator(o0bVar.d);
        }
        return b76.m(15, 0);
    }

    @Override // b76
    public final boolean l() {
        s1b s1bVar = this.f;
        if (s1bVar.r1) {
            return true;
        }
        xya xyaVar = s1bVar.P;
        return xyaVar != null && xyaVar.f;
    }

    @Override // b76
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        fpb fpbVar;
        ArrayList arrayList;
        to9 adapter = recyclerView.getAdapter();
        p1b p1bVar = adapter instanceof p1b ? (p1b) adapter : null;
        if (p1bVar == null || !p1bVar.M(pp9Var.b()) || !p1bVar.M(pp9Var2.b())) {
            return false;
        }
        int b = pp9Var.b();
        int b2 = pp9Var2.b();
        ArrayList arrayList2 = p1bVar.H;
        if (!p1bVar.h && (fpbVar = p1bVar.s) != null && b >= 0 && b < fpbVar.i.size() && b2 >= 0 && b2 < p1bVar.s.i.size()) {
            if ((p1bVar.s instanceof zob) || p1bVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < p1bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((vh7) p1bVar.s.i.get(i)).i1()));
                }
            } else {
                arrayList = new ArrayList(p1bVar.s.g);
            }
            if (!p1bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                p1bVar.I = true;
            }
            vh7 vh7Var = (vh7) p1bVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(vh7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(vh7Var.i1()));
            p1bVar.s.C(arrayList, false);
            p1bVar.j(b, b2);
        }
        return true;
    }

    @Override // b76
    public final void q(pp9 pp9Var, int i) {
        fpb fpbVar;
        ArrayList arrayList;
        bza bzaVar = this.e;
        if (bzaVar != null && pp9Var != null) {
            bzaVar.j1(false);
        }
        bza bzaVar2 = this.e;
        if (i != 0) {
            if (bzaVar2 != null) {
                bzaVar2.P0(false);
            }
            if (pp9Var != null) {
                pp9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (bzaVar2 != null && (bzaVar2.getAdapter() instanceof p1b)) {
            p1b p1bVar = (p1b) this.e.getAdapter();
            ArrayList arrayList2 = p1bVar.H;
            if (!p1bVar.h && (fpbVar = p1bVar.s) != null && p1bVar.I) {
                if (p1bVar.y) {
                    p1bVar.I = false;
                } else {
                    if ((fpbVar instanceof zob) || p1bVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < p1bVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((vh7) p1bVar.s.i.get(i2)).i1()));
                        }
                    } else {
                        arrayList = fpbVar.g;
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
                        p1bVar.s.C(arrayList, true);
                    }
                    p1bVar.I = false;
                }
            }
        }
        bza bzaVar3 = this.e;
        if (bzaVar3 != null) {
            bzaVar3.setItemAnimator(null);
        }
    }

    @Override // b76
    public final void r(pp9 pp9Var) {
    }
}
