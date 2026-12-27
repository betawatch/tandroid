// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j92 extends ss8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ m92 b;

    public j92(m92 m92Var) {
        this.b = m92Var;
    }

    @Override // ss8, ys8
    public final void C() {
        m92 m92Var = this.b;
        m92Var.c();
        m92Var.i(m92Var.T.h0, false);
    }

    @Override // ss8, ys8
    public final int D(int i, die dieVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((f17) this.a.get(i)).C);
        m92 m92Var = this.b;
        int indexOf = m92Var.h.indexOf(valueOf);
        ArrayList arrayList = m92Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            m92Var.c();
            return m92Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        m92Var.h.remove(indexOf);
        m92Var.c();
        return indexOf;
    }

    @Override // ss8, ys8
    public final int G() {
        return this.b.h.size();
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        f17 f17Var;
        ArrayList arrayList;
        m92 m92Var = this.b;
        n92 n92Var = m92Var.T;
        ArrayList arrayList2 = m92Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (f17Var = (f17) this.a.get(i)) != null) {
            int size = arrayList2.size();
            l92 l92Var = null;
            k92 k92Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                l92Var = (l92) arrayList2.get(i2);
                if (l92Var != null && (arrayList = l92Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        k92 k92Var2 = (k92) arrayList.get(i3);
                        if (k92Var2 != null && k92Var2.b == f17Var && k92Var2.k > 0.5d) {
                            k92Var = (k92) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (k92Var != null) {
                        break;
                    }
                }
            }
            if (l92Var != null && k92Var != null) {
                zs8 zs8Var = new zs8();
                int[] iArr = new int[2];
                m92Var.getLocationInWindow(iArr);
                zs8Var.b = iArr[0];
                zs8Var.c = iArr[1] + ((int) l92Var.a);
                zs8Var.k = 1.0f;
                zs8Var.d = m92Var;
                ImageReceiver imageReceiver = k92Var.c;
                zs8Var.a = imageReceiver;
                zs8Var.e = imageReceiver.o();
                zs8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = k92Var.q;
                zs8Var.j = (int) (-m92Var.getY());
                zs8Var.i = m92Var.getHeight() - ((int) (((-m92Var.getY()) + n92Var.N.getHeight()) - n92Var.d.i0()));
                return zs8Var;
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((f17) obj).C);
        m92 m92Var = this.b;
        if (m92Var.h.size() <= 1 || (indexOf = m92Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        m92Var.h.remove(indexOf);
        m92Var.c();
        return indexOf;
    }

    @Override // ss8, ys8
    public final int S(int i) {
        f17 f17Var;
        if (i < 0 || i >= this.a.size() || (f17Var = (f17) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(f17Var.C));
    }

    @Override // ss8, ys8
    public final void X(int i) {
        f17 f17Var;
        ArrayList arrayList;
        boolean z;
        m92 m92Var = this.b;
        ArrayList arrayList2 = m92Var.b;
        if (i < 0 || i >= this.a.size() || (f17Var = (f17) this.a.get(i)) == null) {
            return;
        }
        int i2 = f17Var.C;
        m92Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            l92 l92Var = (l92) arrayList2.get(i3);
            if (l92Var != null && (arrayList = l92Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    k92 k92Var = (k92) arrayList.get(i4);
                    if (k92Var != null && k92Var.b.C == i2) {
                        k92Var.f(f17Var);
                    }
                }
                h92 h92Var = l92Var.k;
                if (h92Var == null || ((ArrayList) h92Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) l92Var.k.f).size(); i5++) {
                        if (((f17) ((ArrayList) l92Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) l92Var.k.f).set(i5, f17Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    l92Var.b(l92Var.k, true);
                }
            }
        }
        m92Var.g();
        m92Var.invalidate();
    }

    @Override // ss8, ys8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // ss8, ys8
    public final boolean t() {
        return false;
    }

    @Override // ss8, ys8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // ss8, ys8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((f17) this.a.get(i)).C));
    }
}
