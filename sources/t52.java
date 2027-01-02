// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t52 extends kf8 {
    public ArrayList a = new ArrayList();
    public final /* synthetic */ w52 b;

    public t52(w52 w52Var) {
        this.b = w52Var;
    }

    @Override // kf8, qf8
    public final void C() {
        w52 w52Var = this.b;
        w52Var.c();
        w52Var.i(w52Var.T.h0, false);
    }

    @Override // kf8, qf8
    public final int D(int i, bmf bmfVar) {
        if (i < 0 || i >= this.a.size()) {
            return -1;
        }
        Integer valueOf = Integer.valueOf(((vp6) this.a.get(i)).C);
        w52 w52Var = this.b;
        int indexOf = w52Var.h.indexOf(valueOf);
        ArrayList arrayList = w52Var.h;
        if (indexOf < 0) {
            arrayList.add(valueOf);
            w52Var.c();
            return w52Var.h.size() - 1;
        }
        if (arrayList.size() <= 1) {
            return -1;
        }
        w52Var.h.remove(indexOf);
        w52Var.c();
        return indexOf;
    }

    @Override // kf8, qf8
    public final int G() {
        return this.b.h.size();
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vp6 vp6Var;
        ArrayList arrayList;
        w52 w52Var = this.b;
        x52 x52Var = w52Var.T;
        ArrayList arrayList2 = w52Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (vp6Var = (vp6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            v52 v52Var = null;
            u52 u52Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                v52Var = (v52) arrayList2.get(i2);
                if (v52Var != null && (arrayList = v52Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        u52 u52Var2 = (u52) arrayList.get(i3);
                        if (u52Var2 != null && u52Var2.b == vp6Var && u52Var2.k > 0.5d) {
                            u52Var = (u52) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (u52Var != null) {
                        break;
                    }
                }
            }
            if (v52Var != null && u52Var != null) {
                rf8 rf8Var = new rf8();
                int[] iArr = new int[2];
                w52Var.getLocationInWindow(iArr);
                rf8Var.b = iArr[0];
                rf8Var.c = iArr[1] + ((int) v52Var.a);
                rf8Var.k = 1.0f;
                rf8Var.d = w52Var;
                ImageReceiver imageReceiver = u52Var.c;
                rf8Var.a = imageReceiver;
                rf8Var.e = imageReceiver.o();
                rf8Var.h = new int[]{(int) r7.left, (int) r7.top, (int) r7.right, (int) r7.bottom};
                RectF rectF = u52Var.q;
                rf8Var.j = (int) (-w52Var.getY());
                rf8Var.i = w52Var.getHeight() - ((int) (((-w52Var.getY()) + x52Var.N.getHeight()) - x52Var.d.i0()));
                return rf8Var;
            }
        }
        return null;
    }

    @Override // kf8, qf8
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((vp6) obj).C);
        w52 w52Var = this.b;
        if (w52Var.h.size() <= 1 || (indexOf = w52Var.h.indexOf(valueOf)) < 0) {
            return -1;
        }
        w52Var.h.remove(indexOf);
        w52Var.c();
        return indexOf;
    }

    @Override // kf8, qf8
    public final int S(int i) {
        vp6 vp6Var;
        if (i < 0 || i >= this.a.size() || (vp6Var = (vp6) this.a.get(i)) == null) {
            return -1;
        }
        return this.b.h.indexOf(Integer.valueOf(vp6Var.C));
    }

    @Override // kf8, qf8
    public final void X(int i) {
        vp6 vp6Var;
        ArrayList arrayList;
        boolean z;
        w52 w52Var = this.b;
        ArrayList arrayList2 = w52Var.b;
        if (i < 0 || i >= this.a.size() || (vp6Var = (vp6) this.a.get(i)) == null) {
            return;
        }
        int i2 = vp6Var.C;
        w52Var.invalidate();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            v52 v52Var = (v52) arrayList2.get(i3);
            if (v52Var != null && (arrayList = v52Var.h) != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    u52 u52Var = (u52) arrayList.get(i4);
                    if (u52Var != null && u52Var.b.C == i2) {
                        u52Var.f(vp6Var);
                    }
                }
                r52 r52Var = v52Var.k;
                if (r52Var == null || ((ArrayList) r52Var.f) == null) {
                    z = false;
                } else {
                    z = false;
                    for (int i5 = 0; i5 < ((ArrayList) v52Var.k.f).size(); i5++) {
                        if (((vp6) ((ArrayList) v52Var.k.f).get(i5)).C == i2) {
                            ((ArrayList) v52Var.k.f).set(i5, vp6Var);
                            z = true;
                        }
                    }
                }
                if (z) {
                    v52Var.b(v52Var.k, true);
                }
            }
        }
        w52Var.g();
        w52Var.invalidate();
    }

    @Override // kf8, qf8
    public final ArrayList d() {
        return this.b.h;
    }

    @Override // kf8, qf8
    public final boolean t() {
        return false;
    }

    @Override // kf8, qf8
    public final HashMap u() {
        return this.b.d;
    }

    @Override // kf8, qf8
    public final boolean w(int i) {
        if (i < 0 || i >= this.a.size()) {
            return false;
        }
        return this.b.h.contains(Integer.valueOf(((vp6) this.a.get(i)).C));
    }
}
