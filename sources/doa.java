// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class doa extends kc9 {
    public final Context c;
    public final wy9 d;
    public boolean h;
    public xla s;
    public final /* synthetic */ toa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final e1a n = new e1a(this, 29);
    public final gd9 r = new gd9();
    public final hy5 w = new hy5(new p20(this, 7));
    public final HashSet x = new HashSet();

    public doa(toa toaVar, Context context) {
        this.y = toaVar;
        this.c = context;
        wy9 F1 = toaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (toaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        vy9 vy9Var;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            long dialogId = mh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    vy9Var = null;
                    break;
                } else {
                    if (((vy9) arrayList.get(i)).a == dialogId) {
                        vy9Var = (vy9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (vy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(vy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = vy9Var.a;
            toa toaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && toaVar.F1) {
                    toaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !toaVar.F1) {
                    toaVar.l1(true);
                    r7 r7Var = toaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = toaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            toaVar.j1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    vy9 vy9Var2 = (vy9) arrayList.get(i2);
                    if (vy9Var2.a != longValue) {
                        i2++;
                    } else if (!vy9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = toaVar.y0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = toaVar.z0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            mh3Var.e0(hashSet.contains(Long.valueOf(vy9Var.a)), true);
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

    @Override // rc9
    public final int b() {
        return this.f.size();
    }

    @Override // rc9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((vy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // rc9
    public final int d(int i) {
        return 13;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            ArrayList arrayList = this.f;
            vy9 vy9Var = (vy9) arrayList.get(i);
            mh3Var.f0(vy9Var.a, vy9Var.d, vy9Var.c(), false, false);
            mh3Var.t0 = true;
            mh3Var.e0(this.x.contains(Long.valueOf(vy9Var.a)), false);
            mh3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        coa coaVar = new coa(this, this.c);
        toa toaVar = this.y;
        coaVar.setDialogCellDelegate(toaVar);
        coaVar.s0 = true;
        uub.h(wtb.d6, toaVar.I1, coaVar);
        return new vb9(coaVar);
    }
}
