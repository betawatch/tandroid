// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dla extends k99 {
    public final Context c;
    public final wv9 d;
    public boolean h;
    public xia s;
    public final /* synthetic */ sla y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jz9 n = new jz9(this, 26);
    public final fa9 r = new fa9();
    public final mv5 w = new mv5(new r10(this, 7));
    public final HashSet x = new HashSet();

    public dla(sla slaVar, Context context) {
        this.y = slaVar;
        this.c = context;
        wv9 F1 = slaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (slaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        vv9 vv9Var;
        if (view instanceof xf3) {
            xf3 xf3Var = (xf3) view;
            long dialogId = xf3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    vv9Var = null;
                    break;
                } else {
                    if (((vv9) arrayList.get(i)).a == dialogId) {
                        vv9Var = (vv9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (vv9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(vv9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = vv9Var.a;
            sla slaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && slaVar.F1) {
                    slaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !slaVar.F1) {
                    slaVar.l1(true);
                    r7 r7Var = slaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = slaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            slaVar.j1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    vv9 vv9Var2 = (vv9) arrayList.get(i2);
                    if (vv9Var2.a != longValue) {
                        i2++;
                    } else if (!vv9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = slaVar.y0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = slaVar.z0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            xf3Var.d0(hashSet.contains(Long.valueOf(vv9Var.a)), true);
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

    @Override // r99
    public final int b() {
        return this.f.size();
    }

    @Override // r99
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((vv9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // r99
    public final int d(int i) {
        return 13;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        if (view instanceof xf3) {
            xf3 xf3Var = (xf3) view;
            ArrayList arrayList = this.f;
            vv9 vv9Var = (vv9) arrayList.get(i);
            xf3Var.e0(vv9Var.a, vv9Var.d, vv9Var.c(), false, false);
            xf3Var.t0 = true;
            xf3Var.d0(this.x.contains(Long.valueOf(vv9Var.a)), false);
            xf3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        cla claVar = new cla(this, this.c);
        sla slaVar = this.y;
        claVar.setDialogCellDelegate(slaVar);
        claVar.s0 = true;
        nrb.h(pqb.d6, slaVar.I1, claVar);
        return new v89(claVar);
    }
}
