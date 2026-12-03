// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eoa extends lc9 {
    public final Context c;
    public final xy9 d;
    public boolean h;
    public yla s;
    public final /* synthetic */ uoa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final f1a n = new f1a(this, 29);
    public final hd9 r = new hd9();
    public final iy5 w = new iy5(new p20(this, 7));
    public final HashSet x = new HashSet();

    public eoa(uoa uoaVar, Context context) {
        this.y = uoaVar;
        this.c = context;
        xy9 F1 = uoaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (uoaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        wy9 wy9Var;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            long dialogId = mh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    wy9Var = null;
                    break;
                } else {
                    if (((wy9) arrayList.get(i)).a == dialogId) {
                        wy9Var = (wy9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (wy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(wy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = wy9Var.a;
            uoa uoaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && uoaVar.F1) {
                    uoaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !uoaVar.F1) {
                    uoaVar.l1(true);
                    r7 r7Var = uoaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = uoaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            uoaVar.j1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    wy9 wy9Var2 = (wy9) arrayList.get(i2);
                    if (wy9Var2.a != longValue) {
                        i2++;
                    } else if (!wy9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = uoaVar.y0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = uoaVar.z0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            mh3Var.e0(hashSet.contains(Long.valueOf(wy9Var.a)), true);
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

    @Override // sc9
    public final int b() {
        return this.f.size();
    }

    @Override // sc9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((wy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // sc9
    public final int d(int i) {
        return 13;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            ArrayList arrayList = this.f;
            wy9 wy9Var = (wy9) arrayList.get(i);
            mh3Var.f0(wy9Var.a, wy9Var.d, wy9Var.c(), false, false);
            mh3Var.t0 = true;
            mh3Var.e0(this.x.contains(Long.valueOf(wy9Var.a)), false);
            mh3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        doa doaVar = new doa(this, this.c);
        uoa uoaVar = this.y;
        doaVar.setDialogCellDelegate(uoaVar);
        doaVar.s0 = true;
        vub.h(xtb.d6, uoaVar.I1, doaVar);
        return new wb9(doaVar);
    }
}
