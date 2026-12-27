// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d1b extends no9 {
    public final Context c;
    public final iba d;
    public boolean h;
    public bza s;
    public final /* synthetic */ s1b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final yja n = new yja(this, 20);
    public final hp9 r = new hp9();
    public final e76 w = new e76(new i40(this, 7));
    public final HashSet x = new HashSet();

    public d1b(s1b s1bVar, Context context) {
        this.y = s1bVar;
        this.c = context;
        iba J1 = s1bVar.k1.getMessagesController().J1();
        this.d = J1;
        if (s1bVar.k0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        hba hbaVar;
        if (view instanceof vl3) {
            vl3 vl3Var = (vl3) view;
            long dialogId = vl3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    hbaVar = null;
                    break;
                } else {
                    if (((hba) arrayList.get(i)).a == dialogId) {
                        hbaVar = (hba) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (hbaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(hbaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = hbaVar.a;
            s1b s1bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && s1bVar.r1) {
                    s1bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !s1bVar.r1) {
                    s1bVar.r1(true);
                    t7 t7Var = s1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = s1bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            s1bVar.p1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    hba hbaVar2 = (hba) arrayList.get(i2);
                    if (hbaVar2.a != longValue) {
                        i2++;
                    } else if (!hbaVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = s1bVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = s1bVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            vl3Var.a0(hashSet.contains(Long.valueOf(hbaVar.a)), true);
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

    @Override // to9
    public final int b() {
        return this.f.size();
    }

    @Override // to9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((hba) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // to9
    public final int d(int i) {
        return 13;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        if (view instanceof vl3) {
            vl3 vl3Var = (vl3) view;
            ArrayList arrayList = this.f;
            hba hbaVar = (hba) arrayList.get(i);
            vl3Var.b0(hbaVar.a, hbaVar.d, hbaVar.c(), false, false);
            vl3Var.v0 = true;
            vl3Var.a0(this.x.contains(Long.valueOf(hbaVar.a)), false);
            vl3Var.w2 = i + 1 < arrayList.size();
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.y;
        int currentAccount = s1bVar.k1.getCurrentAccount();
        krd krdVar = s1bVar.u1;
        c1b c1bVar = new c1b(this, this.c, currentAccount, krdVar);
        c1bVar.setDialogCellDelegate(s1bVar);
        c1bVar.u0 = true;
        qsd.h(ord.X5, krdVar, c1bVar);
        return new yn9(c1bVar);
    }
}
