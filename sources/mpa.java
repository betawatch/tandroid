// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mpa extends sd9 {
    public final Context c;
    public final e0a d;
    public boolean h;
    public hna s;
    public final /* synthetic */ bqa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final yma n = new yma((Object) this, (byte) 4);
    public final me9 r = new me9();
    public final ty5 w = new ty5(new q20(this, 7));
    public final HashSet x = new HashSet();

    public mpa(bqa bqaVar, Context context) {
        this.y = bqaVar;
        this.c = context;
        e0a F1 = bqaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (bqaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        d0a d0aVar;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            long dialogId = mh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    d0aVar = null;
                    break;
                } else {
                    if (((d0a) arrayList.get(i)).a == dialogId) {
                        d0aVar = (d0a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (d0aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(d0aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = d0aVar.a;
            bqa bqaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && bqaVar.F1) {
                    bqaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !bqaVar.F1) {
                    bqaVar.p1(true);
                    s7 s7Var = bqaVar.x0;
                    if (s7Var != null) {
                        s7Var.setVisibility(8);
                    }
                    s7 s7Var2 = bqaVar.w0;
                    if (s7Var2 != null) {
                        s7Var2.setVisibility(8);
                    }
                }
            }
            bqaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    d0a d0aVar2 = (d0a) arrayList.get(i2);
                    if (d0aVar2.a != longValue) {
                        i2++;
                    } else if (!d0aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            s7 s7Var3 = bqaVar.y0;
            if (s7Var3 != null) {
                s7Var3.setVisibility(z ? 8 : 0);
            }
            s7 s7Var4 = bqaVar.z0;
            if (s7Var4 != null) {
                s7Var4.setVisibility(z ? 0 : 8);
            }
            mh3Var.d0(hashSet.contains(Long.valueOf(d0aVar.a)), true);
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

    @Override // yd9
    public final int b() {
        return this.f.size();
    }

    @Override // yd9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((d0a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // yd9
    public final int d(int i) {
        return 13;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            ArrayList arrayList = this.f;
            d0a d0aVar = (d0a) arrayList.get(i);
            mh3Var.e0(d0aVar.a, d0aVar.d, d0aVar.c(), false, false);
            mh3Var.t0 = true;
            mh3Var.d0(this.x.contains(Long.valueOf(d0aVar.a)), false);
            mh3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        lpa lpaVar = new lpa(this, this.c);
        bqa bqaVar = this.y;
        lpaVar.setDialogCellDelegate(bqaVar);
        lpaVar.s0 = true;
        jwb.h(lvb.d6, bqaVar.I1, lpaVar);
        return new dd9(lpaVar);
    }
}
