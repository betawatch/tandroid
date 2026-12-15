// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class esa extends fg9 {
    public final Context c;
    public final n2a d;
    public boolean h;
    public wpa s;
    public final /* synthetic */ tsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final bfa n = new bfa(this, 12);
    public final zg9 r = new zg9();
    public final b16 w = new b16(new z20(this, 7));
    public final HashSet x = new HashSet();

    public esa(tsa tsaVar, Context context) {
        this.y = tsaVar;
        this.c = context;
        n2a F1 = tsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (tsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        m2a m2aVar;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            long dialogId = ki3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    m2aVar = null;
                    break;
                } else {
                    if (((m2a) arrayList.get(i)).a == dialogId) {
                        m2aVar = (m2a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (m2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(m2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = m2aVar.a;
            tsa tsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && tsaVar.F1) {
                    tsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !tsaVar.F1) {
                    tsaVar.p1(true);
                    t7 t7Var = tsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = tsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            tsaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    m2a m2aVar2 = (m2a) arrayList.get(i2);
                    if (m2aVar2.a != longValue) {
                        i2++;
                    } else if (!m2aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = tsaVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = tsaVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            ki3Var.c0(hashSet.contains(Long.valueOf(m2aVar.a)), true);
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

    @Override // lg9
    public final int b() {
        return this.f.size();
    }

    @Override // lg9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((m2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // lg9
    public final int d(int i) {
        return 13;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            ArrayList arrayList = this.f;
            m2a m2aVar = (m2a) arrayList.get(i);
            ki3Var.d0(m2aVar.a, m2aVar.d, m2aVar.c(), false, false);
            ki3Var.s0 = true;
            ki3Var.c0(this.x.contains(Long.valueOf(m2aVar.a)), false);
            ki3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.y;
        int currentAccount = tsaVar.y1.getCurrentAccount();
        cyb cybVar = tsaVar.I1;
        dsa dsaVar = new dsa(this, this.c, currentAccount, cybVar);
        dsaVar.setDialogCellDelegate(tsaVar);
        dsaVar.r0 = true;
        izb.h(gyb.X5, cybVar, dsaVar);
        return new qf9(dsaVar);
    }
}
