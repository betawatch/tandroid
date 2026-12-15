// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cra extends y06 {
    public wpa e;
    public final /* synthetic */ tsa f;

    public cra(tsa tsaVar) {
        this.f = tsaVar;
    }

    @Override // y06
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        super.a(recyclerView, hh9Var);
        hh9Var.a.setPressed(false);
    }

    @Override // y06
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        lg9 adapter = recyclerView.getAdapter();
        qsa qsaVar = adapter instanceof qsa ? (qsa) adapter : null;
        if (!l() || qsaVar == null || !qsaVar.M(hh9Var.b())) {
            return y06.m(0, 0);
        }
        nra nraVar = this.f.n0[0];
        wpa wpaVar = nraVar != null ? nraVar.h : null;
        this.e = wpaVar;
        if (wpaVar != null) {
            wpaVar.setItemAnimator(nraVar.d);
        }
        return y06.m(15, 0);
    }

    @Override // y06
    public final boolean l() {
        tsa tsaVar = this.f;
        if (tsaVar.F1) {
            return true;
        }
        spa spaVar = tsaVar.c0;
        return spaVar != null && spaVar.f;
    }

    @Override // y06
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        xfb xfbVar;
        ArrayList arrayList;
        lg9 adapter = recyclerView.getAdapter();
        qsa qsaVar = adapter instanceof qsa ? (qsa) adapter : null;
        if (qsaVar == null || !qsaVar.M(hh9Var.b()) || !qsaVar.M(hh9Var2.b())) {
            return false;
        }
        int b = hh9Var.b();
        int b2 = hh9Var2.b();
        ArrayList arrayList2 = qsaVar.E;
        if (!qsaVar.h && (xfbVar = qsaVar.s) != null && b >= 0 && b < xfbVar.i.size() && b2 >= 0 && b2 < qsaVar.s.i.size()) {
            if ((qsaVar.s instanceof rfb) || qsaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < qsaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((db7) qsaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(qsaVar.s.g);
            }
            if (!qsaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                qsaVar.F = true;
            }
            db7 db7Var = (db7) qsaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(db7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(db7Var.f1()));
            qsaVar.s.C(arrayList, false);
            qsaVar.j(b, b2);
        }
        return true;
    }

    @Override // y06
    public final void q(hh9 hh9Var, int i) {
        xfb xfbVar;
        ArrayList arrayList;
        wpa wpaVar = this.e;
        if (wpaVar != null && hh9Var != null) {
            wpaVar.i1(false);
        }
        wpa wpaVar2 = this.e;
        if (i != 0) {
            if (wpaVar2 != null) {
                wpaVar2.O0(false);
            }
            if (hh9Var != null) {
                hh9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (wpaVar2 != null && (wpaVar2.getAdapter() instanceof qsa)) {
            qsa qsaVar = (qsa) this.e.getAdapter();
            ArrayList arrayList2 = qsaVar.E;
            if (!qsaVar.h && (xfbVar = qsaVar.s) != null && qsaVar.F) {
                if (qsaVar.y) {
                    qsaVar.F = false;
                } else {
                    if ((xfbVar instanceof rfb) || qsaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < qsaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((db7) qsaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = xfbVar.g;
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
                        qsaVar.s.C(arrayList, true);
                    }
                    qsaVar.F = false;
                }
            }
        }
        wpa wpaVar3 = this.e;
        if (wpaVar3 != null) {
            wpaVar3.setItemAnimator(null);
        }
    }

    @Override // y06
    public final void r(hh9 hh9Var) {
    }
}
