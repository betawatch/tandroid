// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l0b extends tn9 {
    public final Context c;
    public final qaa d;
    public boolean h;
    public kya s;
    public final /* synthetic */ a1b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kia n = new kia(this, 22);
    public final no9 r = new no9();
    public final j76 w = new j76(new k40(this, 7));
    public final HashSet x = new HashSet();

    public l0b(a1b a1bVar, Context context) {
        this.y = a1bVar;
        this.c = context;
        qaa J1 = a1bVar.k1.getMessagesController().J1();
        this.d = J1;
        if (a1bVar.k0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        paa paaVar;
        if (view instanceof am3) {
            am3 am3Var = (am3) view;
            long dialogId = am3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    paaVar = null;
                    break;
                } else {
                    if (((paa) arrayList.get(i)).a == dialogId) {
                        paaVar = (paa) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (paaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(paaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = paaVar.a;
            a1b a1bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && a1bVar.r1) {
                    a1bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !a1bVar.r1) {
                    a1bVar.r1(true);
                    t7 t7Var = a1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = a1bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            a1bVar.p1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    paa paaVar2 = (paa) arrayList.get(i2);
                    if (paaVar2.a != longValue) {
                        i2++;
                    } else if (!paaVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = a1bVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = a1bVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            am3Var.a0(hashSet.contains(Long.valueOf(paaVar.a)), true);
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

    @Override // zn9
    public final int b() {
        return this.f.size();
    }

    @Override // zn9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((paa) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // zn9
    public final int d(int i) {
        return 13;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        if (view instanceof am3) {
            am3 am3Var = (am3) view;
            ArrayList arrayList = this.f;
            paa paaVar = (paa) arrayList.get(i);
            am3Var.b0(paaVar.a, paaVar.d, paaVar.c(), false, false);
            am3Var.v0 = true;
            am3Var.a0(this.x.contains(Long.valueOf(paaVar.a)), false);
            am3Var.v2 = i + 1 < arrayList.size();
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.y;
        int currentAccount = a1bVar.k1.getCurrentAccount();
        z6c z6cVar = a1bVar.u1;
        k0b k0bVar = new k0b(this, this.c, currentAccount, z6cVar);
        k0bVar.setDialogCellDelegate(a1bVar);
        k0bVar.u0 = true;
        f8c.h(d7c.X5, z6cVar, k0bVar);
        return new en9(k0bVar);
    }
}
