// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m72 extends bi8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ p72 b;

    public m72(p72 p72Var) {
        this.b = p72Var;
    }

    @Override // bi8, hi8
    public final void C() {
        p72 p72Var = this.b;
        p72Var.c();
        p72Var.i(p72Var.Q.e0, false);
    }

    @Override // bi8, hi8
    public final int D(int i, pkc pkcVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((ms6) this.a.get(i)).C);
        p72 p72Var = this.b;
        int indexOf = p72Var.h.indexOf(valueOf);
        ArrayList arrayList = p72Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            p72Var.c();
            return p72Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        p72Var.h.remove(indexOf);
        p72Var.c();
        return indexOf;
    }

    @Override // bi8, hi8
    public final int G() {
        return this.b.h.size();
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ms6 ms6Var;
        ArrayList arrayList;
        p72 p72Var = this.b;
        q72 q72Var = p72Var.Q;
        ArrayList arrayList2 = p72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (ms6Var = (ms6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            o72 o72Var = null;
            n72 n72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                o72Var = (o72) arrayList2.get(i2);
                if (o72Var != null && (arrayList = o72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        n72 n72Var2 = (n72) arrayList.get(i3);
                        if (n72Var2 != null && n72Var2.b == ms6Var && n72Var2.k > 0.5d) {
                            n72Var = (n72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (n72Var != null) {
                        break;
                    }
                }
            }
            if (o72Var != null && n72Var != null) {
                ii8 ii8Var = new ii8();
                int[] iArr = new int[2];
                p72Var.getLocationInWindow(iArr);
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1] + ((int) o72Var.a);
                ii8Var.k = 1.0f;
                ii8Var.d = p72Var;
                ImageReceiver imageReceiver = n72Var.c;
                ii8Var.a = imageReceiver;
                ii8Var.e = imageReceiver.p();
                ii8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = n72Var.q;
                ii8Var.j = (int) (-p72Var.getY());
                ii8Var.i = p72Var.getHeight() - ((int) (((-p72Var.getY()) + q72Var.K.getHeight()) - q72Var.d.i0()));
                return ii8Var;
            }
        }
        return null;
    }

    @Override // bi8, hi8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((ms6) obj).C);
        p72 p72Var = this.b;
        if (p72Var.h.size() <= 1 || (indexOf = p72Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        p72Var.h.remove(indexOf);
        p72Var.c();
        return indexOf;
    }

    @Override // bi8, hi8
    public final int S(int i) {
        ms6 ms6Var;
        if (i < 0 || i >= this.a.size() || (ms6Var = (ms6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(ms6Var.C));
    }

    @Override // bi8, hi8
    public final void X(int i) {
        ms6 ms6Var;
        ArrayList arrayList;
        boolean z;
        p72 p72Var = this.b;
        ArrayList arrayList2 = p72Var.b;
        if (i < 0 || i >= this.a.size() || (ms6Var = (ms6) this.a.get(i)) == null) {
            return;
        }
        int i2 = ms6Var.C;
        p72Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            o72 o72Var = (o72) arrayList2.get(i3);
            if (o72Var != null && (arrayList = o72Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    n72 n72Var = (n72) arrayList.get(i4);
                    if (n72Var != null && n72Var.b.C == i2) {
                        n72Var.f(ms6Var);
                    }
                }
                k72 k72Var = o72Var.k;
                if (k72Var == null || ((ArrayList) k72Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) o72Var.k.f).size(); i5++) {
                        if (((ms6) ((ArrayList) o72Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) o72Var.k.f).set(i5, ms6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    o72Var.b(o72Var.k, true);
                }
            }
        }
        p72Var.g();
        p72Var.invalidate();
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
        return this.b.h.contains(Integer.valueOf(((ms6) this.a.get(i)).C));
    }
}
