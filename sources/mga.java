// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mga extends z79 {
    public final Context c;
    public final ht9 d;
    public boolean h;
    public ifa s;
    public final /* synthetic */ yga y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final j1a n = new j1a(this, 21);
    public final r89 r = new r89();
    public final zv5 w = new zv5(new n30(this, 7));
    public final HashSet x = new HashSet();

    public mga(yga ygaVar, Context context) {
        this.y = ygaVar;
        this.c = context;
        ht9 J1 = ygaVar.k1.getMessagesController().J1();
        this.d = J1;
        if (ygaVar.l0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        gt9 gt9Var;
        if (view instanceof fg3) {
            fg3 fg3Var = (fg3) view;
            long dialogId = fg3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    gt9Var = null;
                    break;
                } else {
                    if (((gt9) arrayList.get(i)).a == dialogId) {
                        gt9Var = (gt9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (gt9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(gt9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = gt9Var.a;
            yga ygaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && ygaVar.r1) {
                    ygaVar.s1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !ygaVar.r1) {
                    ygaVar.s1(true);
                    t7 t7Var = ygaVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = ygaVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            ygaVar.q1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    gt9 gt9Var2 = (gt9) arrayList.get(i2);
                    if (gt9Var2.a != longValue) {
                        i2++;
                    } else if (!gt9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = ygaVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = ygaVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            fg3Var.Y(hashSet.contains(Long.valueOf(gt9Var.a)), true);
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

    @Override // d89
    public final int b() {
        return this.f.size();
    }

    @Override // d89
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((gt9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // d89
    public final int d(int i) {
        return 13;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        if (view instanceof fg3) {
            fg3 fg3Var = (fg3) view;
            ArrayList arrayList = this.f;
            gt9 gt9Var = (gt9) arrayList.get(i);
            fg3Var.Z(gt9Var.a, gt9Var.d, gt9Var.c(), false, false);
            fg3Var.v0 = true;
            fg3Var.Y(this.x.contains(Long.valueOf(gt9Var.a)), false);
            fg3Var.w2 = i + 1 < arrayList.size();
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        yga ygaVar = this.y;
        int currentAccount = ygaVar.k1.getCurrentAccount();
        ave aveVar = ygaVar.u1;
        lga lgaVar = new lga(this, this.c, currentAccount, aveVar);
        lgaVar.setDialogCellDelegate(ygaVar);
        lgaVar.u0 = true;
        fwe.h(eve.X5, aveVar, lgaVar);
        return new k79(lgaVar);
    }
}
