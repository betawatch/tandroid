// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class csa extends dg9 {
    public final Context c;
    public final l2a d;
    public boolean h;
    public upa s;
    public final /* synthetic */ rsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final afa n = new afa(this, 11);
    public final xg9 r = new xg9();
    public final z06 w = new z06(new z20(this, 7));
    public final HashSet x = new HashSet();

    public csa(rsa rsaVar, Context context) {
        this.y = rsaVar;
        this.c = context;
        l2a F1 = rsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (rsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        k2a k2aVar;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            long dialogId = ki3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    k2aVar = null;
                    break;
                } else {
                    if (((k2a) arrayList.get(i)).a == dialogId) {
                        k2aVar = (k2a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (k2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(k2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = k2aVar.a;
            rsa rsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && rsaVar.F1) {
                    rsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !rsaVar.F1) {
                    rsaVar.p1(true);
                    t7 t7Var = rsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = rsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            rsaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    k2a k2aVar2 = (k2a) arrayList.get(i2);
                    if (k2aVar2.a != longValue) {
                        i2++;
                    } else if (!k2aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = rsaVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = rsaVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            ki3Var.c0(hashSet.contains(Long.valueOf(k2aVar.a)), true);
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

    @Override // jg9
    public final int b() {
        return this.f.size();
    }

    @Override // jg9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((k2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // jg9
    public final int d(int i) {
        return 13;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            ArrayList arrayList = this.f;
            k2a k2aVar = (k2a) arrayList.get(i);
            ki3Var.d0(k2aVar.a, k2aVar.d, k2aVar.c(), false, false);
            ki3Var.s0 = true;
            ki3Var.c0(this.x.contains(Long.valueOf(k2aVar.a)), false);
            ki3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.y;
        int currentAccount = rsaVar.y1.getCurrentAccount();
        ayb aybVar = rsaVar.I1;
        bsa bsaVar = new bsa(this, this.c, currentAccount, aybVar);
        bsaVar.setDialogCellDelegate(rsaVar);
        bsaVar.r0 = true;
        gzb.h(eyb.X5, aybVar, bsaVar);
        return new of9(bsaVar);
    }
}
