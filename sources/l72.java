// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l72 extends bi8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ o72 b;

    public l72(o72 o72Var) {
        this.b = o72Var;
    }

    @Override // bi8, hi8
    public final void C() {
        o72 o72Var = this.b;
        o72Var.c();
        o72Var.i(o72Var.Q.e0, false);
    }

    @Override // bi8, hi8
    public final int D(int i, pkc pkcVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((ls6) this.a.get(i)).C);
        o72 o72Var = this.b;
        int indexOf = o72Var.h.indexOf(valueOf);
        ArrayList arrayList = o72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            o72Var.c();
            return o72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        o72Var.h.remove(indexOf);
        o72Var.c();
        return indexOf;
    }

    @Override // bi8, hi8
    public final int G() {
        return this.b.h.size();
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ls6 ls6Var;
        ArrayList arrayList;
        o72 o72Var = this.b;
        p72 p72Var = o72Var.Q;
        ArrayList arrayList2 = o72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (ls6Var = (ls6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            n72 n72Var = null;
            m72 m72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                n72Var = (n72) arrayList2.get(i2);
                if (n72Var != null && (arrayList = n72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        m72 m72Var2 = (m72) arrayList.get(i3);
                        if (m72Var2 != null && m72Var2.b == ls6Var && m72Var2.k > 0.5d) {
                            m72Var = (m72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (m72Var != null) {
                        break;
                    }
                }
            }
            if (n72Var != null && m72Var != null) {
                ii8 ii8Var = new ii8();
                int[] iArr = new int[2];
                o72Var.getLocationInWindow(iArr);
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1] + ((int) n72Var.a);
                ii8Var.k = 1.0f;
                ii8Var.d = o72Var;
                ImageReceiver imageReceiver = m72Var.c;
                ii8Var.a = imageReceiver;
                ii8Var.e = imageReceiver.p();
                ii8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = m72Var.q;
                ii8Var.j = (int) (-o72Var.getY());
                ii8Var.i = o72Var.getHeight() - ((int) (((-o72Var.getY()) + p72Var.K.getHeight()) - p72Var.d.i0()));
                return ii8Var;
            }
        }
        return null;
    }

    @Override // bi8, hi8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((ls6) obj).C);
        o72 o72Var = this.b;
        if (o72Var.h.size() <= 1 || (indexOf = o72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        o72Var.h.remove(indexOf);
        o72Var.c();
        return indexOf;
    }

    @Override // bi8, hi8
    public final int S(int i) {
        ls6 ls6Var;
        if (i < 0 || i >= this.a.size() || (ls6Var = (ls6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(ls6Var.C));
    }

    @Override // bi8, hi8
    public final void X(int i) {
        ls6 ls6Var;
        ArrayList arrayList;
        boolean z;
        o72 o72Var = this.b;
        ArrayList arrayList2 = o72Var.b;
        if (i < 0 || i >= this.a.size() || (ls6Var = (ls6) this.a.get(i)) == null) {
            return;
        }
        int i2 = ls6Var.C;
        o72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            n72 n72Var = (n72) arrayList2.get(i3);
            if (n72Var != null && (arrayList = n72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    m72 m72Var = (m72) arrayList.get(i4);
                    if (m72Var != null && m72Var.b.C == i2) {
                        m72Var.f(ls6Var);
                    }
                }
                j72 j72Var = n72Var.k;
                if (j72Var == null || ((ArrayList) j72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) n72Var.k.f).size(); i5++) {
                        if (((ls6) ((ArrayList) n72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) n72Var.k.f).set(i5, ls6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    n72Var.b(n72Var.k, true);
                }
            }
        }
        o72Var.g();
        o72Var.invalidate();
    }

    @Override // bi8, hi8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // bi8, hi8
    public final boolean t() {
        return false;
    }

    @Override // bi8, hi8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // bi8, hi8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((ls6) this.a.get(i)).C));
    }
}
