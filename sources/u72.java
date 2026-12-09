// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u72 extends xk8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ x72 b;

    public u72(x72 x72Var) {
        this.b = x72Var;
    }

    @Override // xk8, dl8
    public final void C() {
        x72 x72Var = this.b;
        x72Var.c();
        x72Var.i(x72Var.Q.e0, false);
    }

    @Override // xk8, dl8
    public final int D(int i, gnc gncVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((hu6) this.a.get(i)).C);
        x72 x72Var = this.b;
        int indexOf = x72Var.h.indexOf(valueOf);
        ArrayList arrayList = x72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            x72Var.c();
            return x72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        x72Var.h.remove(indexOf);
        x72Var.c();
        return indexOf;
    }

    @Override // xk8, dl8
    public final int G() {
        return this.b.h.size();
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hu6 hu6Var;
        ArrayList arrayList;
        x72 x72Var = this.b;
        y72 y72Var = x72Var.Q;
        ArrayList arrayList2 = x72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (hu6Var = (hu6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            w72 w72Var = null;
            v72 v72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                w72Var = (w72) arrayList2.get(i2);
                if (w72Var != null && (arrayList = w72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        v72 v72Var2 = (v72) arrayList.get(i3);
                        if (v72Var2 != null && v72Var2.b == hu6Var && v72Var2.k > 0.5d) {
                            v72Var = (v72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (v72Var != null) {
                        break;
                    }
                }
            }
            if (w72Var != null && v72Var != null) {
                el8 el8Var = new el8();
                int[] iArr = new int[2];
                x72Var.getLocationInWindow(iArr);
                el8Var.b = iArr[0];
                el8Var.c = iArr[1] + ((int) w72Var.a);
                el8Var.k = 1.0f;
                el8Var.d = x72Var;
                ImageReceiver imageReceiver = v72Var.c;
                el8Var.a = imageReceiver;
                el8Var.e = imageReceiver.p();
                el8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = v72Var.q;
                el8Var.j = (int) (-x72Var.getY());
                el8Var.i = x72Var.getHeight() - ((int) (((-x72Var.getY()) + y72Var.K.getHeight()) - y72Var.d.i0()));
                return el8Var;
            }
        }
        return null;
    }

    @Override // xk8, dl8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((hu6) obj).C);
        x72 x72Var = this.b;
        if (x72Var.h.size() <= 1 || (indexOf = x72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        x72Var.h.remove(indexOf);
        x72Var.c();
        return indexOf;
    }

    @Override // xk8, dl8
    public final int S(int i) {
        hu6 hu6Var;
        if (i < 0 || i >= this.a.size() || (hu6Var = (hu6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(hu6Var.C));
    }

    @Override // xk8, dl8
    public final void X(int i) {
        hu6 hu6Var;
        ArrayList arrayList;
        boolean z;
        x72 x72Var = this.b;
        ArrayList arrayList2 = x72Var.b;
        if (i < 0 || i >= this.a.size() || (hu6Var = (hu6) this.a.get(i)) == null) {
            return;
        }
        int i2 = hu6Var.C;
        x72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            w72 w72Var = (w72) arrayList2.get(i3);
            if (w72Var != null && (arrayList = w72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    v72 v72Var = (v72) arrayList.get(i4);
                    if (v72Var != null && v72Var.b.C == i2) {
                        v72Var.f(hu6Var);
                    }
                }
                s72 s72Var = w72Var.k;
                if (s72Var == null || ((ArrayList) s72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) w72Var.k.f).size(); i5++) {
                        if (((hu6) ((ArrayList) w72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) w72Var.k.f).set(i5, hu6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    w72Var.b(w72Var.k, true);
                }
            }
        }
        x72Var.g();
        x72Var.invalidate();
    }

    @Override // xk8, dl8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // xk8, dl8
    public final boolean t() {
        return false;
    }

    @Override // xk8, dl8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // xk8, dl8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((hu6) this.a.get(i)).C));
    }
}
