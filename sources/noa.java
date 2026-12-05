// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class noa extends qy5 {
    public hna e;
    public final /* synthetic */ bqa f;

    public noa(bqa bqaVar) {
        this.f = bqaVar;
    }

    @Override // qy5
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        super.a(recyclerView, ue9Var);
        ue9Var.a.setPressed(false);
    }

    @Override // qy5
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        yd9 adapter = recyclerView.getAdapter();
        ypa ypaVar = adapter instanceof ypa ? (ypa) adapter : null;
        if (!l() || ypaVar == null || !ypaVar.M(ue9Var.b())) {
            return qy5.m(0, 0);
        }
        xoa xoaVar = this.f.n0[0];
        hna hnaVar = xoaVar != null ? xoaVar.h : null;
        this.e = hnaVar;
        if (hnaVar != null) {
            hnaVar.setItemAnimator(xoaVar.d);
        }
        return qy5.m(15, 0);
    }

    @Override // qy5
    public final boolean l() {
        bqa bqaVar = this.f;
        if (bqaVar.F1) {
            return true;
        }
        dna dnaVar = bqaVar.c0;
        return dnaVar != null && dnaVar.f;
    }

    @Override // qy5
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        fdb fdbVar;
        ArrayList arrayList;
        yd9 adapter = recyclerView.getAdapter();
        ypa ypaVar = adapter instanceof ypa ? (ypa) adapter : null;
        if (ypaVar == null || !ypaVar.M(ue9Var.b()) || !ypaVar.M(ue9Var2.b())) {
            return false;
        }
        int b = ue9Var.b();
        int b2 = ue9Var2.b();
        ArrayList arrayList2 = ypaVar.E;
        if (!ypaVar.h && (fdbVar = ypaVar.s) != null && b >= 0 && b < fdbVar.i.size() && b2 >= 0 && b2 < ypaVar.s.i.size()) {
            if ((ypaVar.s instanceof zcb) || ypaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < ypaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((e97) ypaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(ypaVar.s.g);
            }
            if (!ypaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                ypaVar.F = true;
            }
            e97 e97Var = (e97) ypaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(e97Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(e97Var.f1()));
            ypaVar.s.C(arrayList, false);
            ypaVar.j(b, b2);
        }
        return true;
    }

    @Override // qy5
    public final void q(ue9 ue9Var, int i) {
        fdb fdbVar;
        ArrayList arrayList;
        hna hnaVar = this.e;
        if (hnaVar != null && ue9Var != null) {
            hnaVar.h1(false);
        }
        hna hnaVar2 = this.e;
        if (i != 0) {
            if (hnaVar2 != null) {
                hnaVar2.M0(false);
            }
            if (ue9Var != null) {
                ue9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (hnaVar2 != null && (hnaVar2.getAdapter() instanceof ypa)) {
            ypa ypaVar = (ypa) this.e.getAdapter();
            ArrayList arrayList2 = ypaVar.E;
            if (!ypaVar.h && (fdbVar = ypaVar.s) != null && ypaVar.F) {
                if (ypaVar.y) {
                    ypaVar.F = false;
                } else {
                    if ((fdbVar instanceof zcb) || ypaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < ypaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((e97) ypaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = fdbVar.g;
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
                        ypaVar.s.C(arrayList, true);
                    }
                    ypaVar.F = false;
                }
            }
        }
        hna hnaVar3 = this.e;
        if (hnaVar3 != null) {
            hnaVar3.setItemAnimator(null);
        }
    }

    @Override // qy5
    public final void r(ue9 ue9Var) {
    }
}
