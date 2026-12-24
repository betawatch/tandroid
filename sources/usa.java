// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class usa extends j16 {
    public tra e;
    public final /* synthetic */ kua f;

    public usa(kua kuaVar) {
        this.f = kuaVar;
    }

    @Override // j16
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override // j16
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        gi9 adapter = recyclerView.getAdapter();
        hua huaVar = adapter instanceof hua ? (hua) adapter : null;
        if (!l() || huaVar == null || !huaVar.M(cj9Var.b())) {
            return j16.m(0, 0);
        }
        gta gtaVar = this.f.V[0];
        tra traVar = gtaVar != null ? gtaVar.h : null;
        this.e = traVar;
        if (traVar != null) {
            traVar.setItemAnimator(gtaVar.d);
        }
        return j16.m(15, 0);
    }

    @Override // j16
    public final boolean l() {
        kua kuaVar = this.f;
        if (kuaVar.o1) {
            return true;
        }
        pra praVar = kuaVar.M;
        return praVar != null && praVar.f;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        rhb rhbVar;
        ArrayList arrayList;
        gi9 adapter = recyclerView.getAdapter();
        hua huaVar = adapter instanceof hua ? (hua) adapter : null;
        if (huaVar == null || !huaVar.M(cj9Var.b()) || !huaVar.M(cj9Var2.b())) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        ArrayList arrayList2 = huaVar.E;
        if (!huaVar.h && (rhbVar = huaVar.s) != null && b >= 0 && b < rhbVar.i.size() && b2 >= 0 && b2 < huaVar.s.i.size()) {
            if ((huaVar.s instanceof lhb) || huaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < huaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((fc7) huaVar.s.i.get(i)).i1()));
                }
            } else {
                arrayList = new ArrayList(huaVar.s.g);
            }
            if (!huaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                huaVar.F = true;
            }
            fc7 fc7Var = (fc7) huaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(fc7Var.i1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(fc7Var.i1()));
            huaVar.s.C(arrayList, false);
            huaVar.j(b, b2);
        }
        return true;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        rhb rhbVar;
        ArrayList arrayList;
        tra traVar = this.e;
        if (traVar != null && cj9Var != null) {
            traVar.j1(false);
        }
        tra traVar2 = this.e;
        if (i != 0) {
            if (traVar2 != null) {
                traVar2.P0(false);
            }
            if (cj9Var != null) {
                cj9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (traVar2 != null && (traVar2.getAdapter() instanceof hua)) {
            hua huaVar = (hua) this.e.getAdapter();
            ArrayList arrayList2 = huaVar.E;
            if (!huaVar.h && (rhbVar = huaVar.s) != null && huaVar.F) {
                if (huaVar.y) {
                    huaVar.F = false;
                } else {
                    if ((rhbVar instanceof lhb) || huaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < huaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((fc7) huaVar.s.i.get(i2)).i1()));
                        }
                    } else {
                        arrayList = rhbVar.g;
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
                        huaVar.s.C(arrayList, true);
                    }
                    huaVar.F = false;
                }
            }
        }
        tra traVar3 = this.e;
        if (traVar3 != null) {
            traVar3.setItemAnimator(null);
        }
    }

    @Override // j16
    public final void r(cj9 cj9Var) {
    }
}
