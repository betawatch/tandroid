// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e0b extends on9 {
    public final Context c;
    public final jaa d;
    public boolean h;
    public cya s;
    public final /* synthetic */ t0b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final xia n = new xia(this, 20);
    public final io9 r = new io9();
    public final c76 w = new c76(new i40(this, 7));
    public final HashSet x = new HashSet();

    public e0b(t0b t0bVar, Context context) {
        this.y = t0bVar;
        this.c = context;
        jaa J1 = t0bVar.k1.getMessagesController().J1();
        this.d = J1;
        if (t0bVar.k0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        iaa iaaVar;
        if (view instanceof ul3) {
            ul3 ul3Var = (ul3) view;
            long dialogId = ul3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    iaaVar = null;
                    break;
                } else {
                    if (((iaa) arrayList.get(i)).a == dialogId) {
                        iaaVar = (iaa) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (iaaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(iaaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = iaaVar.a;
            t0b t0bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && t0bVar.r1) {
                    t0bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !t0bVar.r1) {
                    t0bVar.r1(true);
                    t7 t7Var = t0bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = t0bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            t0bVar.p1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    iaa iaaVar2 = (iaa) arrayList.get(i2);
                    if (iaaVar2.a != longValue) {
                        i2++;
                    } else if (!iaaVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = t0bVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = t0bVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            ul3Var.a0(hashSet.contains(Long.valueOf(iaaVar.a)), true);
        }
    }

    public final void F(boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(this.d.j);
        if (z) {
            f();
        }
    }

    @Override // un9
    public final int b() {
        return this.f.size();
    }

    @Override // un9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((iaa) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // un9
    public final int d(int i) {
        return 13;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        if (view instanceof ul3) {
            ul3 ul3Var = (ul3) view;
            ArrayList arrayList = this.f;
            iaa iaaVar = (iaa) arrayList.get(i);
            ul3Var.b0(iaaVar.a, iaaVar.d, iaaVar.c(), false, false);
            ul3Var.v0 = true;
            ul3Var.a0(this.x.contains(Long.valueOf(iaaVar.a)), false);
            ul3Var.w2 = i + 1 < arrayList.size();
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        t0b t0bVar = this.y;
        int currentAccount = t0bVar.k1.getCurrentAccount();
        bqd bqdVar = t0bVar.u1;
        d0b d0bVar = new d0b(this, this.c, currentAccount, bqdVar);
        d0bVar.setDialogCellDelegate(t0bVar);
        d0bVar.u0 = true;
        hrd.h(fqd.X5, bqdVar, d0bVar);
        return new zm9(d0bVar);
    }
}
