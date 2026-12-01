// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pna extends sb9 {
    public final Context c;
    public final gy9 d;
    public boolean h;
    public jla s;
    public final /* synthetic */ eoa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final w0a n = new w0a(this, 28);
    public final qc9 r = new qc9();
    public final ox5 w = new ox5(new c20(this, 7));
    public final HashSet x = new HashSet();

    public pna(eoa eoaVar, Context context) {
        this.y = eoaVar;
        this.c = context;
        gy9 F1 = eoaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (eoaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        fy9 fy9Var;
        if (view instanceof tg3) {
            tg3 tg3Var = (tg3) view;
            long dialogId = tg3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    fy9Var = null;
                    break;
                } else {
                    if (((fy9) arrayList.get(i)).a == dialogId) {
                        fy9Var = (fy9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (fy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(fy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = fy9Var.a;
            eoa eoaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && eoaVar.F1) {
                    eoaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !eoaVar.F1) {
                    eoaVar.l1(true);
                    r7 r7Var = eoaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = eoaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            eoaVar.j1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    fy9 fy9Var2 = (fy9) arrayList.get(i2);
                    if (fy9Var2.a != longValue) {
                        i2++;
                    } else if (!fy9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = eoaVar.y0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = eoaVar.z0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            tg3Var.d0(hashSet.contains(Long.valueOf(fy9Var.a)), true);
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

    @Override // bc9
    public final int b() {
        return this.f.size();
    }

    @Override // bc9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((fy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // bc9
    public final int d(int i) {
        return 13;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        if (view instanceof tg3) {
            tg3 tg3Var = (tg3) view;
            ArrayList arrayList = this.f;
            fy9 fy9Var = (fy9) arrayList.get(i);
            tg3Var.e0(fy9Var.a, fy9Var.d, fy9Var.c(), false, false);
            tg3Var.t0 = true;
            tg3Var.d0(this.x.contains(Long.valueOf(fy9Var.a)), false);
            tg3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ona onaVar = new ona(this, this.c);
        eoa eoaVar = this.y;
        onaVar.setDialogCellDelegate(eoaVar);
        onaVar.s0 = true;
        aub.h(ctb.d6, eoaVar.I1, onaVar);
        return new db9(onaVar);
    }
}
