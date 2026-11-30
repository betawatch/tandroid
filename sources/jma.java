// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jma extends qa9 {
    public final Context c;
    public final ex9 d;
    public boolean h;
    public dka s;
    public final /* synthetic */ yma y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final q0a n = new q0a(this, 26);
    public final mb9 r = new mb9();
    public final pw5 w = new pw5(new r10(this, 7));
    public final HashSet x = new HashSet();

    public jma(yma ymaVar, Context context) {
        this.y = ymaVar;
        this.c = context;
        ex9 F1 = ymaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (ymaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        dx9 dx9Var;
        if (view instanceof ag3) {
            ag3 ag3Var = (ag3) view;
            long dialogId = ag3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    dx9Var = null;
                    break;
                } else {
                    if (((dx9) arrayList.get(i)).a == dialogId) {
                        dx9Var = (dx9) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (dx9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(dx9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = dx9Var.a;
            yma ymaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && ymaVar.F1) {
                    ymaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !ymaVar.F1) {
                    ymaVar.l1(true);
                    r7 r7Var = ymaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = ymaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            ymaVar.j1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    dx9 dx9Var2 = (dx9) arrayList.get(i2);
                    if (dx9Var2.a != longValue) {
                        i2++;
                    } else if (!dx9Var2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = ymaVar.y0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(z ? 8 : 0);
            }
            r7 r7Var4 = ymaVar.z0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(z ? 0 : 8);
            }
            ag3Var.e0(hashSet.contains(Long.valueOf(dx9Var.a)), true);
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

    @Override // xa9
    public final int b() {
        return this.f.size();
    }

    @Override // xa9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((dx9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // xa9
    public final int d(int i) {
        return 13;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        if (view instanceof ag3) {
            ag3 ag3Var = (ag3) view;
            ArrayList arrayList = this.f;
            dx9 dx9Var = (dx9) arrayList.get(i);
            ag3Var.f0(dx9Var.a, dx9Var.d, dx9Var.c(), false, false);
            ag3Var.t0 = true;
            ag3Var.e0(this.x.contains(Long.valueOf(dx9Var.a)), false);
            ag3Var.t2 = i + 1 < arrayList.size();
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ima imaVar = new ima(this, this.c);
        yma ymaVar = this.y;
        imaVar.setDialogCellDelegate(ymaVar);
        imaVar.s0 = true;
        vsb.h(xrb.d6, ymaVar.I1, imaVar);
        return new ba9(imaVar);
    }
}
