// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bsa extends cg9 {
    public final Context c;
    public final k2a d;
    public boolean h;
    public tpa s;
    public final /* synthetic */ qsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final zea n = new zea(this, 11);
    public final wg9 r = new wg9();
    public final y06 w = new y06(new z20(this, 7));
    public final HashSet x = new HashSet();

    public bsa(qsa qsaVar, Context context) {
        this.y = qsaVar;
        this.c = context;
        k2a F1 = qsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (qsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        j2a j2aVar;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            long dialogId = ki3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    j2aVar = null;
                    break;
                } else {
                    if (((j2a) arrayList.get(i)).a == dialogId) {
                        j2aVar = (j2a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (j2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(j2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = j2aVar.a;
            qsa qsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && qsaVar.F1) {
                    qsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !qsaVar.F1) {
                    qsaVar.p1(true);
                    t7 t7Var = qsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = qsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            qsaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    j2a j2aVar2 = (j2a) arrayList.get(i2);
                    if (j2aVar2.a != longValue) {
                        i2++;
                    } else if (!j2aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = qsaVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = qsaVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            ki3Var.c0(hashSet.contains(Long.valueOf(j2aVar.a)), true);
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

    @Override // ig9
    public final int b() {
        return this.f.size();
    }

    @Override // ig9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((j2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // ig9
    public final int d(int i) {
        return 13;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            ArrayList arrayList = this.f;
            j2a j2aVar = (j2a) arrayList.get(i);
            ki3Var.d0(j2aVar.a, j2aVar.d, j2aVar.c(), false, false);
            ki3Var.s0 = true;
            ki3Var.c0(this.x.contains(Long.valueOf(j2aVar.a)), false);
            ki3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.y;
        int currentAccount = qsaVar.y1.getCurrentAccount();
        yxb yxbVar = qsaVar.I1;
        asa asaVar = new asa(this, this.c, currentAccount, yxbVar);
        asaVar.setDialogCellDelegate(qsaVar);
        asaVar.r0 = true;
        ezb.h(cyb.X5, yxbVar, asaVar);
        return new nf9(asaVar);
    }
}
