// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gla extends qb9 {
    public final Context c;
    public final px9 d;
    public boolean h;
    public yja s;
    public final /* synthetic */ tla y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final d5a n = new d5a(this, 22);
    public final jc9 r = new jc9();
    public final cy5 w = new cy5(new o30(this, 7));
    public final HashSet x = new HashSet();

    public gla(tla tlaVar, Context context) {
        this.y = tlaVar;
        this.c = context;
        px9 J1 = tlaVar.k1.getMessagesController().J1();
        this.d = J1;
        if (tlaVar.l0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        ox9 ox9Var;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            long dialogId = hh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    ox9Var = null;
                    break;
                } else {
                    if (((ox9) arrayList.get(i)).a == dialogId) {
                        ox9Var = (ox9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (ox9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(ox9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = ox9Var.a;
            tla tlaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && tlaVar.r1) {
                    tlaVar.s1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !tlaVar.r1) {
                    tlaVar.s1(true);
                    t7 t7Var = tlaVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = tlaVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            tlaVar.q1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    ox9 ox9Var2 = (ox9) arrayList.get(i2);
                    if (ox9Var2.a != longValue) {
                        i2++;
                    } else if (!ox9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = tlaVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = tlaVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            hh3Var.a0(hashSet.contains(Long.valueOf(ox9Var.a)), true);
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

    @Override // vb9
    public final int b() {
        return this.f.size();
    }

    @Override // vb9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((ox9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // vb9
    public final int d(int i) {
        return 13;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            ArrayList arrayList = this.f;
            ox9 ox9Var = (ox9) arrayList.get(i);
            hh3Var.b0(ox9Var.a, ox9Var.d, ox9Var.c(), false, false);
            hh3Var.v0 = true;
            hh3Var.a0(this.x.contains(Long.valueOf(ox9Var.a)), false);
            hh3Var.w2 = i + 1 < arrayList.size();
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.y;
        int currentAccount = tlaVar.k1.getCurrentAccount();
        wue wueVar = tlaVar.u1;
        fla flaVar = new fla(this, this.c, currentAccount, wueVar);
        flaVar.setDialogCellDelegate(tlaVar);
        flaVar.u0 = true;
        bwe.h(ave.X5, wueVar, flaVar);
        return new bb9(flaVar);
    }
}
