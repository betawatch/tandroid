// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r72 extends ol8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ u72 b;

    public r72(u72 u72Var) {
        this.b = u72Var;
    }

    @Override // ol8, ul8
    public final void C() {
        u72 u72Var = this.b;
        u72Var.c();
        u72Var.i(u72Var.Q.e0, false);
    }

    @Override // ol8, ul8
    public final int D(int i, qoc qocVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((qu6) this.a.get(i)).C);
        u72 u72Var = this.b;
        int indexOf = u72Var.h.indexOf(valueOf);
        ArrayList arrayList = u72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            u72Var.c();
            return u72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        u72Var.h.remove(indexOf);
        u72Var.c();
        return indexOf;
    }

    @Override // ol8, ul8
    public final int G() {
        return this.b.h.size();
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qu6 qu6Var;
        ArrayList arrayList;
        u72 u72Var = this.b;
        v72 v72Var = u72Var.Q;
        ArrayList arrayList2 = u72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (qu6Var = (qu6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            t72 t72Var = null;
            s72 s72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                t72Var = (t72) arrayList2.get(i2);
                if (t72Var != null && (arrayList = t72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        s72 s72Var2 = (s72) arrayList.get(i3);
                        if (s72Var2 != null && s72Var2.b == qu6Var && s72Var2.k > 0.5d) {
                            s72Var = (s72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (s72Var != null) {
                        break;
                    }
                }
            }
            if (t72Var != null && s72Var != null) {
                vl8 vl8Var = new vl8();
                int[] iArr = new int[2];
                u72Var.getLocationInWindow(iArr);
                vl8Var.b = iArr[0];
                vl8Var.c = iArr[1] + ((int) t72Var.a);
                vl8Var.k = 1.0f;
                vl8Var.d = u72Var;
                ImageReceiver imageReceiver = s72Var.c;
                vl8Var.a = imageReceiver;
                vl8Var.e = imageReceiver.p();
                vl8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = s72Var.q;
                vl8Var.j = (int) (-u72Var.getY());
                vl8Var.i = u72Var.getHeight() - ((int) (((-u72Var.getY()) + v72Var.K.getHeight()) - v72Var.d.i0()));
                return vl8Var;
            }
        }
        return null;
    }

    @Override // ol8, ul8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((qu6) obj).C);
        u72 u72Var = this.b;
        if (u72Var.h.size() <= 1 || (indexOf = u72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        u72Var.h.remove(indexOf);
        u72Var.c();
        return indexOf;
    }

    @Override // ol8, ul8
    public final int S(int i) {
        qu6 qu6Var;
        if (i < 0 || i >= this.a.size() || (qu6Var = (qu6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(qu6Var.C));
    }

    @Override // ol8, ul8
    public final void X(int i) {
        qu6 qu6Var;
        ArrayList arrayList;
        boolean z;
        u72 u72Var = this.b;
        ArrayList arrayList2 = u72Var.b;
        if (i < 0 || i >= this.a.size() || (qu6Var = (qu6) this.a.get(i)) == null) {
            return;
        }
        int i2 = qu6Var.C;
        u72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            t72 t72Var = (t72) arrayList2.get(i3);
            if (t72Var != null && (arrayList = t72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    s72 s72Var = (s72) arrayList.get(i4);
                    if (s72Var != null && s72Var.b.C == i2) {
                        s72Var.f(qu6Var);
                    }
                }
                p72 p72Var = t72Var.k;
                if (p72Var == null || ((ArrayList) p72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) t72Var.k.f).size(); i5++) {
                        if (((qu6) ((ArrayList) t72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) t72Var.k.f).set(i5, qu6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    t72Var.b(t72Var.k, true);
                }
            }
        }
        u72Var.g();
        u72Var.invalidate();
    }

    @Override // ol8, ul8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // ol8, ul8
    public final boolean t() {
        return false;
    }

    @Override // ol8, ul8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // ol8, ul8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((qu6) this.a.get(i)).C));
    }
}
