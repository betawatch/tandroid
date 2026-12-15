// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r72 extends sl8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ u72 b;

    public r72(u72 u72Var) {
        this.b = u72Var;
    }

    @Override // sl8, yl8
    public final void C() {
        u72 u72Var = this.b;
        u72Var.c();
        u72Var.i(u72Var.Q.e0, false);
    }

    @Override // sl8, yl8
    public final int D(int i, zoc zocVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((uu6) this.a.get(i)).C);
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

    @Override // sl8, yl8
    public final int G() {
        return this.b.h.size();
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uu6 uu6Var;
        ArrayList arrayList;
        u72 u72Var = this.b;
        v72 v72Var = u72Var.Q;
        ArrayList arrayList2 = u72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (uu6Var = (uu6) this.a.get(i)) != null) {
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
                        if (s72Var2 != null && s72Var2.b == uu6Var && s72Var2.k > 0.5d) {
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
                zl8 zl8Var = new zl8();
                int[] iArr = new int[2];
                u72Var.getLocationInWindow(iArr);
                zl8Var.b = iArr[0];
                zl8Var.c = iArr[1] + ((int) t72Var.a);
                zl8Var.k = 1.0f;
                zl8Var.d = u72Var;
                ImageReceiver imageReceiver = s72Var.c;
                zl8Var.a = imageReceiver;
                zl8Var.e = imageReceiver.p();
                zl8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = s72Var.q;
                zl8Var.j = (int) (-u72Var.getY());
                zl8Var.i = u72Var.getHeight() - ((int) (((-u72Var.getY()) + v72Var.K.getHeight()) - v72Var.d.i0()));
                return zl8Var;
            }
        }
        return null;
    }

    @Override // sl8, yl8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((uu6) obj).C);
        u72 u72Var = this.b;
        if (u72Var.h.size() <= 1 || (indexOf = u72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        u72Var.h.remove(indexOf);
        u72Var.c();
        return indexOf;
    }

    @Override // sl8, yl8
    public final int S(int i) {
        uu6 uu6Var;
        if (i < 0 || i >= this.a.size() || (uu6Var = (uu6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(uu6Var.C));
    }

    @Override // sl8, yl8
    public final void X(int i) {
        uu6 uu6Var;
        ArrayList arrayList;
        boolean z;
        u72 u72Var = this.b;
        ArrayList arrayList2 = u72Var.b;
        if (i < 0 || i >= this.a.size() || (uu6Var = (uu6) this.a.get(i)) == null) {
            return;
        }
        int i2 = uu6Var.C;
        u72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            t72 t72Var = (t72) arrayList2.get(i3);
            if (t72Var != null && (arrayList = t72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    s72 s72Var = (s72) arrayList.get(i4);
                    if (s72Var != null && s72Var.b.C == i2) {
                        s72Var.f(uu6Var);
                    }
                }
                p72 p72Var = t72Var.k;
                if (p72Var == null || ((ArrayList) p72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) t72Var.k.f).size(); i5++) {
                        if (((uu6) ((ArrayList) t72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) t72Var.k.f).set(i5, uu6Var);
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

    @Override // sl8, yl8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // sl8, yl8
    public final boolean t() {
        return false;
    }

    @Override // sl8, yl8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // sl8, yl8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((uu6) this.a.get(i)).C));
    }
}
