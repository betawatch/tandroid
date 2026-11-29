// default package

import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b72 extends if8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ e72 b;

    public b72(e72 e72Var) {
        this.b = e72Var;
    }

    @Override // if8, of8
    public final void C() {
        e72 e72Var = this.b;
        e72Var.c();
        e72Var.i(e72Var.Q.Q, false);
    }

    @Override // if8, of8
    public final int D(int i, qhc qhcVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((lq6) this.a.get(i)).C);
        e72 e72Var = this.b;
        int indexOf = e72Var.h.indexOf(valueOf);
        ArrayList arrayList = e72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            e72Var.c();
            return e72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        e72Var.h.remove(indexOf);
        e72Var.c();
        return indexOf;
    }

    @Override // if8, of8
    public final int G() {
        return this.b.h.size();
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lq6 lq6Var;
        ArrayList arrayList;
        e72 e72Var = this.b;
        ArrayList arrayList2 = e72Var.b;
        f72 f72Var = e72Var.Q;
        if (i >= 0 && i < this.a.size() && w(i) && (lq6Var = (lq6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            d72 d72Var = null;
            c72 c72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                d72Var = (d72) arrayList2.get(i2);
                if (d72Var != null && (arrayList = d72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        c72 c72Var2 = (c72) arrayList.get(i3);
                        if (c72Var2 != null && c72Var2.b == lq6Var && c72Var2.k > 0.5d) {
                            c72Var = (c72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (c72Var != null) {
                        break;
                    }
                }
            }
            if (d72Var != null && c72Var != null) {
                pf8 pf8Var = new pf8();
                int[] iArr = new int[2];
                e72Var.getLocationInWindow(iArr);
                if (Build.VERSION.SDK_INT < 26) {
                    iArr[0] = iArr[0] - f72Var.b.Q();
                }
                pf8Var.b = iArr[0];
                pf8Var.c = iArr[1] + ((int) d72Var.a);
                pf8Var.k = 1.0f;
                pf8Var.d = e72Var;
                ImageReceiver imageReceiver = c72Var.c;
                pf8Var.a = imageReceiver;
                pf8Var.e = imageReceiver.p();
                pf8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = c72Var.q;
                pf8Var.j = (int) (-e72Var.getY());
                pf8Var.i = e72Var.getHeight() - ((int) (((-e72Var.getY()) + f72Var.r.getHeight()) - f72Var.b.U0()));
                return pf8Var;
            }
        }
        return null;
    }

    @Override // if8, of8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((lq6) obj).C);
        e72 e72Var = this.b;
        if (e72Var.h.size() <= 1 || (indexOf = e72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        e72Var.h.remove(indexOf);
        e72Var.c();
        return indexOf;
    }

    @Override // if8, of8
    public final int S(int i) {
        lq6 lq6Var;
        if (i < 0 || i >= this.a.size() || (lq6Var = (lq6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(lq6Var.C));
    }

    @Override // if8, of8
    public final void X(int i) {
        lq6 lq6Var;
        ArrayList arrayList;
        boolean z;
        e72 e72Var = this.b;
        ArrayList arrayList2 = e72Var.b;
        if (i < 0 || i >= this.a.size() || (lq6Var = (lq6) this.a.get(i)) == null) {
            return;
        }
        int i2 = lq6Var.C;
        e72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            d72 d72Var = (d72) arrayList2.get(i3);
            if (d72Var != null && (arrayList = d72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    c72 c72Var = (c72) arrayList.get(i4);
                    if (c72Var != null && c72Var.b.C == i2) {
                        c72Var.f(lq6Var);
                    }
                }
                z62 z62Var = d72Var.k;
                if (z62Var == null || ((ArrayList) z62Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) d72Var.k.f).size(); i5++) {
                        if (((lq6) ((ArrayList) d72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) d72Var.k.f).set(i5, lq6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    d72Var.b(d72Var.k, true);
                }
            }
        }
        e72Var.g();
        e72Var.invalidate();
    }

    @Override // if8, of8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // if8, of8
    public final boolean t() {
        return false;
    }

    @Override // if8, of8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // if8, of8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((lq6) this.a.get(i)).C));
    }
}
