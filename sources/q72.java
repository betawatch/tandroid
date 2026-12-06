// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q72 extends qj8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ t72 b;

    public q72(t72 t72Var) {
        this.b = t72Var;
    }

    @Override // qj8, wj8
    public final void C() {
        t72 t72Var = this.b;
        t72Var.c();
        t72Var.i(t72Var.Q.e0, false);
    }

    @Override // qj8, wj8
    public final int D(int i, lmc lmcVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((ct6) this.a.get(i)).C);
        t72 t72Var = this.b;
        int indexOf = t72Var.h.indexOf(valueOf);
        ArrayList arrayList = t72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            t72Var.c();
            return t72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        t72Var.h.remove(indexOf);
        t72Var.c();
        return indexOf;
    }

    @Override // qj8, wj8
    public final int G() {
        return this.b.h.size();
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ct6 ct6Var;
        ArrayList arrayList;
        t72 t72Var = this.b;
        u72 u72Var = t72Var.Q;
        ArrayList arrayList2 = t72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (ct6Var = (ct6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            s72 s72Var = null;
            r72 r72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                s72Var = (s72) arrayList2.get(i2);
                if (s72Var != null && (arrayList = s72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        r72 r72Var2 = (r72) arrayList.get(i3);
                        if (r72Var2 != null && r72Var2.b == ct6Var && r72Var2.k > 0.5d) {
                            r72Var = (r72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (r72Var != null) {
                        break;
                    }
                }
            }
            if (s72Var != null && r72Var != null) {
                xj8 xj8Var = new xj8();
                int[] iArr = new int[2];
                t72Var.getLocationInWindow(iArr);
                xj8Var.b = iArr[0];
                xj8Var.c = iArr[1] + ((int) s72Var.a);
                xj8Var.k = 1.0f;
                xj8Var.d = t72Var;
                ImageReceiver imageReceiver = r72Var.c;
                xj8Var.a = imageReceiver;
                xj8Var.e = imageReceiver.p();
                xj8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = r72Var.q;
                xj8Var.j = (int) (-t72Var.getY());
                xj8Var.i = t72Var.getHeight() - ((int) (((-t72Var.getY()) + u72Var.K.getHeight()) - u72Var.d.i0()));
                return xj8Var;
            }
        }
        return null;
    }

    @Override // qj8, wj8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((ct6) obj).C);
        t72 t72Var = this.b;
        if (t72Var.h.size() <= 1 || (indexOf = t72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        t72Var.h.remove(indexOf);
        t72Var.c();
        return indexOf;
    }

    @Override // qj8, wj8
    public final int S(int i) {
        ct6 ct6Var;
        if (i < 0 || i >= this.a.size() || (ct6Var = (ct6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(ct6Var.C));
    }

    @Override // qj8, wj8
    public final void X(int i) {
        ct6 ct6Var;
        ArrayList arrayList;
        boolean z;
        t72 t72Var = this.b;
        ArrayList arrayList2 = t72Var.b;
        if (i < 0 || i >= this.a.size() || (ct6Var = (ct6) this.a.get(i)) == null) {
            return;
        }
        int i2 = ct6Var.C;
        t72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            s72 s72Var = (s72) arrayList2.get(i3);
            if (s72Var != null && (arrayList = s72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    r72 r72Var = (r72) arrayList.get(i4);
                    if (r72Var != null && r72Var.b.C == i2) {
                        r72Var.f(ct6Var);
                    }
                }
                o72 o72Var = s72Var.k;
                if (o72Var == null || ((ArrayList) o72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) s72Var.k.f).size(); i5++) {
                        if (((ct6) ((ArrayList) s72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) s72Var.k.f).set(i5, ct6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    s72Var.b(s72Var.k, true);
                }
            }
        }
        t72Var.g();
        t72Var.invalidate();
    }

    @Override // qj8, wj8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // qj8, wj8
    public final boolean t() {
        return false;
    }

    @Override // qj8, wj8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // qj8, wj8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((ct6) this.a.get(i)).C));
    }
}
