// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gqa extends jf9 {
    public final Context c;
    public final s1a d;
    public boolean h;
    public roa s;
    public final /* synthetic */ uqa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final i7a n = new i7a(this, 23);
    public final cg9 r = new cg9();
    public final m16 w = new m16(new t30(this, 7));
    public final HashSet x = new HashSet();

    public gqa(uqa uqaVar, Context context) {
        this.y = uqaVar;
        this.c = context;
        s1a J1 = uqaVar.k1.getMessagesController().J1();
        this.d = J1;
        if (uqaVar.l0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        r1a r1aVar;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            long dialogId = xi3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    r1aVar = null;
                    break;
                } else {
                    if (((r1a) arrayList.get(i)).a == dialogId) {
                        r1aVar = (r1a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (r1aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(r1aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = r1aVar.a;
            uqa uqaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && uqaVar.r1) {
                    uqaVar.s1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !uqaVar.r1) {
                    uqaVar.s1(true);
                    r7 r7Var = uqaVar.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = uqaVar.k0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            uqaVar.q1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    r1a r1aVar2 = (r1a) arrayList.get(i2);
                    if (r1aVar2.a != longValue) {
                        i2++;
                    } else if (!r1aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = uqaVar.m0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = uqaVar.n0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            xi3Var.c0(hashSet.contains(Long.valueOf(r1aVar.a)), true);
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

    @Override // of9
    public final int b() {
        return this.f.size();
    }

    @Override // of9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((r1a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // of9
    public final int d(int i) {
        return 13;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            ArrayList arrayList = this.f;
            r1a r1aVar = (r1a) arrayList.get(i);
            xi3Var.d0(r1aVar.a, r1aVar.d, r1aVar.c(), false, false);
            xi3Var.v0 = true;
            xi3Var.c0(this.x.contains(Long.valueOf(r1aVar.a)), false);
            xi3Var.w2 = i + 1 < arrayList.size();
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.y;
        int currentAccount = uqaVar.k1.getCurrentAccount();
        wie wieVar = uqaVar.u1;
        fqa fqaVar = new fqa(this, this.c, currentAccount, wieVar);
        fqaVar.setDialogCellDelegate(uqaVar);
        fqaVar.u0 = true;
        cke.h(aje.X5, wieVar, fqaVar);
        return new ue9(fqaVar);
    }
}
