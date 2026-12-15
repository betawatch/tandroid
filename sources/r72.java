// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class r72 extends ul8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ u72 b;

    public r72(u72 u72Var) {
        this.b = u72Var;
    }

    @Override // ul8, am8
    public final void C() {
        u72 u72Var = this.b;
        u72Var.c();
        u72Var.i(u72Var.Q.e0, false);
    }

    @Override // ul8, am8
    public final int D(int i, bpc bpcVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((wu6) this.a.get(i)).C);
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

    @Override // ul8, am8
    public final int G() {
        return this.b.h.size();
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wu6 wu6Var;
        ArrayList arrayList;
        u72 u72Var = this.b;
        v72 v72Var = u72Var.Q;
        ArrayList arrayList2 = u72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (wu6Var = (wu6) this.a.get(i)) != null) {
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
                        if (s72Var2 != null && s72Var2.b == wu6Var && s72Var2.k > 0.5d) {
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
                bm8 bm8Var = new bm8();
                int[] iArr = new int[2];
                u72Var.getLocationInWindow(iArr);
                bm8Var.b = iArr[0];
                bm8Var.c = iArr[1] + ((int) t72Var.a);
                bm8Var.k = 1.0f;
                bm8Var.d = u72Var;
                ImageReceiver imageReceiver = s72Var.c;
                bm8Var.a = imageReceiver;
                bm8Var.e = imageReceiver.p();
                bm8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = s72Var.q;
                bm8Var.j = (int) (-u72Var.getY());
                bm8Var.i = u72Var.getHeight() - ((int) (((-u72Var.getY()) + v72Var.K.getHeight()) - v72Var.d.i0()));
                return bm8Var;
            }
        }
        return null;
    }

    @Override // ul8, am8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((wu6) obj).C);
        u72 u72Var = this.b;
        if (u72Var.h.size() <= 1 || (indexOf = u72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        u72Var.h.remove(indexOf);
        u72Var.c();
        return indexOf;
    }

    @Override // ul8, am8
    public final int S(int i) {
        wu6 wu6Var;
        if (i < 0 || i >= this.a.size() || (wu6Var = (wu6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(wu6Var.C));
    }

    @Override // ul8, am8
    public final void X(int i) {
        wu6 wu6Var;
        ArrayList arrayList;
        boolean z;
        u72 u72Var = this.b;
        ArrayList arrayList2 = u72Var.b;
        if (i < 0 || i >= this.a.size() || (wu6Var = (wu6) this.a.get(i)) == null) {
            return;
        }
        int i2 = wu6Var.C;
        u72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            t72 t72Var = (t72) arrayList2.get(i3);
            if (t72Var != null && (arrayList = t72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    s72 s72Var = (s72) arrayList.get(i4);
                    if (s72Var != null && s72Var.b.C == i2) {
                        s72Var.f(wu6Var);
                    }
                }
                p72 p72Var = t72Var.k;
                if (p72Var == null || ((ArrayList) p72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) t72Var.k.f).size(); i5++) {
                        if (((wu6) ((ArrayList) t72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) t72Var.k.f).set(i5, wu6Var);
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

    @Override // ul8, am8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // ul8, am8
    public final boolean t() {
        return false;
    }

    @Override // ul8, am8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // ul8, am8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((wu6) this.a.get(i)).C));
    }
}
