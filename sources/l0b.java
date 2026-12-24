// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l0b extends j76 {
    public kza e;
    public final /* synthetic */ a2b f;

    public l0b(a2b a2bVar) {
        this.f = a2bVar;
    }

    @Override // j76
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        super.a(recyclerView, vp9Var);
        vp9Var.a.setPressed(false);
    }

    @Override // j76
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        zo9 adapter = recyclerView.getAdapter();
        x1b x1bVar = adapter instanceof x1b ? (x1b) adapter : null;
        if (!l() || x1bVar == null || !x1bVar.M(vp9Var.b())) {
            return j76.m(0, 0);
        }
        w0b w0bVar = this.f.b0[0];
        kza kzaVar = w0bVar != null ? w0bVar.h : null;
        this.e = kzaVar;
        if (kzaVar != null) {
            kzaVar.setItemAnimator(w0bVar.d);
        }
        return j76.m(15, 0);
    }

    @Override // j76
    public final boolean l() {
        a2b a2bVar = this.f;
        if (a2bVar.r1) {
            return true;
        }
        gza gzaVar = a2bVar.P;
        return gzaVar != null && gzaVar.f;
    }

    @Override // j76
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        mpb mpbVar;
        ArrayList arrayList;
        zo9 adapter = recyclerView.getAdapter();
        x1b x1bVar = adapter instanceof x1b ? (x1b) adapter : null;
        if (x1bVar == null || !x1bVar.M(vp9Var.b()) || !x1bVar.M(vp9Var2.b())) {
            return false;
        }
        int b = vp9Var.b();
        int b2 = vp9Var2.b();
        ArrayList arrayList2 = x1bVar.H;
        if (!x1bVar.h && (mpbVar = x1bVar.s) != null && b >= 0 && b < mpbVar.i.size() && b2 >= 0 && b2 < x1bVar.s.i.size()) {
            if ((x1bVar.s instanceof gpb) || x1bVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < x1bVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((fi7) x1bVar.s.i.get(i)).i1()));
                }
            } else {
                arrayList = new ArrayList(x1bVar.s.g);
            }
            if (!x1bVar.I) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                x1bVar.I = true;
            }
            fi7 fi7Var = (fi7) x1bVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(fi7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(fi7Var.i1()));
            x1bVar.s.C(arrayList, false);
            x1bVar.j(b, b2);
        }
        return true;
    }

    @Override // j76
    public final void q(vp9 vp9Var, int i) {
        mpb mpbVar;
        ArrayList arrayList;
        kza kzaVar = this.e;
        if (kzaVar != null && vp9Var != null) {
            kzaVar.j1(false);
        }
        kza kzaVar2 = this.e;
        if (i != 0) {
            if (kzaVar2 != null) {
                kzaVar2.P0(false);
            }
            if (vp9Var != null) {
                vp9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (kzaVar2 != null && (kzaVar2.getAdapter() instanceof x1b)) {
            x1b x1bVar = (x1b) this.e.getAdapter();
            ArrayList arrayList2 = x1bVar.H;
            if (!x1bVar.h && (mpbVar = x1bVar.s) != null && x1bVar.I) {
                if (x1bVar.y) {
                    x1bVar.I = false;
                } else {
                    if ((mpbVar instanceof gpb) || x1bVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < x1bVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((fi7) x1bVar.s.i.get(i2)).i1()));
                        }
                    } else {
                        arrayList = mpbVar.g;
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
                        x1bVar.s.C(arrayList, true);
                    }
                    x1bVar.I = false;
                }
            }
        }
        kza kzaVar3 = this.e;
        if (kzaVar3 != null) {
            kzaVar3.setItemAnimator(null);
        }
    }

    @Override // j76
    public final void r(vp9 vp9Var) {
    }
}
