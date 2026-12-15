// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ara extends w06 {
    public upa e;
    public final /* synthetic */ rsa f;

    public ara(rsa rsaVar) {
        this.f = rsaVar;
    }

    @Override // w06
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override // w06
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        jg9 adapter = recyclerView.getAdapter();
        osa osaVar = adapter instanceof osa ? (osa) adapter : null;
        if (!l() || osaVar == null || !osaVar.M(fh9Var.b())) {
            return w06.m(0, 0);
        }
        lra lraVar = this.f.n0[0];
        upa upaVar = lraVar != null ? lraVar.h : null;
        this.e = upaVar;
        if (upaVar != null) {
            upaVar.setItemAnimator(lraVar.d);
        }
        return w06.m(15, 0);
    }

    @Override // w06
    public final boolean l() {
        rsa rsaVar = this.f;
        if (rsaVar.F1) {
            return true;
        }
        qpa qpaVar = rsaVar.c0;
        return qpaVar != null && qpaVar.f;
    }

    @Override // w06
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        vfb vfbVar;
        ArrayList arrayList;
        jg9 adapter = recyclerView.getAdapter();
        osa osaVar = adapter instanceof osa ? (osa) adapter : null;
        if (osaVar == null || !osaVar.M(fh9Var.b()) || !osaVar.M(fh9Var2.b())) {
            return false;
        }
        int b = fh9Var.b();
        int b2 = fh9Var2.b();
        ArrayList arrayList2 = osaVar.E;
        if (!osaVar.h && (vfbVar = osaVar.s) != null && b >= 0 && b < vfbVar.i.size() && b2 >= 0 && b2 < osaVar.s.i.size()) {
            if ((osaVar.s instanceof pfb) || osaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < osaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((bb7) osaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(osaVar.s.g);
            }
            if (!osaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                osaVar.F = true;
            }
            bb7 bb7Var = (bb7) osaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(bb7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(bb7Var.f1()));
            osaVar.s.C(arrayList, false);
            osaVar.j(b, b2);
        }
        return true;
    }

    @Override // w06
    public final void q(fh9 fh9Var, int i) {
        vfb vfbVar;
        ArrayList arrayList;
        upa upaVar = this.e;
        if (upaVar != null && fh9Var != null) {
            upaVar.i1(false);
        }
        upa upaVar2 = this.e;
        if (i != 0) {
            if (upaVar2 != null) {
                upaVar2.O0(false);
            }
            if (fh9Var != null) {
                fh9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (upaVar2 != null && (upaVar2.getAdapter() instanceof osa)) {
            osa osaVar = (osa) this.e.getAdapter();
            ArrayList arrayList2 = osaVar.E;
            if (!osaVar.h && (vfbVar = osaVar.s) != null && osaVar.F) {
                if (osaVar.y) {
                    osaVar.F = false;
                } else {
                    if ((vfbVar instanceof pfb) || osaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < osaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((bb7) osaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = vfbVar.g;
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
                        osaVar.s.C(arrayList, true);
                    }
                    osaVar.F = false;
                }
            }
        }
        upa upaVar3 = this.e;
        if (upaVar3 != null) {
            upaVar3.setItemAnimator(null);
        }
    }

    @Override // w06
    public final void r(fh9 fh9Var) {
    }
}
