// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uo8 extends ss8 {
    public final /* synthetic */ bp8 a;

    public uo8(bp8 bp8Var) {
        this.a = bp8Var;
    }

    @Override // ss8, ys8
    public final int D(int i, die dieVar) {
        int j0;
        boolean z;
        bp8 bp8Var = this.a;
        ArrayList arrayList = bp8Var.f;
        ArrayList arrayList2 = bp8Var.c;
        v07 v07Var = bp8Var.N;
        if (v07Var != null) {
            if (i >= 0 && i < v07Var.e.size()) {
                f17 f17Var = (f17) v07Var.e.get(i);
                j0 = bp8Var.j0(-1, f17Var);
                if (j0 == -1) {
                    f17Var.s = dieVar;
                    j0 = arrayList2.indexOf(Integer.valueOf(f17Var.C));
                    z = true;
                } else {
                    f17Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            j17 j17Var = (j17) arrayList.get(i);
            j0 = bp8Var.j0(-1, j17Var);
            if (j0 == -1) {
                j17Var.s = dieVar;
                j0 = arrayList2.indexOf(j17Var.B);
                z = true;
            } else {
                j17Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = bp8Var.O.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = bp8Var.O.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((un8) childAt).e(bp8Var.e ? j0 : -1, z, false);
            } else {
                i2++;
            }
        }
        bp8Var.v0(z ? 1 : 2);
        bp8Var.w0.u();
        return j0;
    }

    @Override // ss8, ys8
    public final void F() {
        bp8 bp8Var = this.a;
        int childCount = bp8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bp8Var.O.getChildAt(i);
            if (childAt instanceof un8) {
                ((un8) childAt).k(true);
            }
        }
    }

    @Override // ss8, ys8
    public final int G() {
        return this.a.b.size();
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        bp8 bp8Var = this.a;
        ArrayList arrayList = bp8Var.f;
        v07 v07Var = bp8Var.N;
        if (bp8Var.b.isEmpty()) {
            if (v07Var != null) {
                if (i < 0 || i >= v07Var.e.size()) {
                    return;
                }
                f17 f17Var = (f17) v07Var.e.get(i);
                f17Var.s = dieVar;
                bp8Var.j0(-1, f17Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                j17 j17Var = (j17) arrayList.get(i);
                j17Var.s = dieVar;
                bp8Var.j0(-1, j17Var);
            }
        }
        bp8Var.r0(i2, z);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bp8 bp8Var = this.a;
        un8 l0 = bp8Var.l0(i);
        if (l0 == null) {
            return null;
        }
        vg0 imageView = l0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = bp8Var.O;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        zs8Var.k = l0.getScale();
        l0.k(false);
        return zs8Var;
    }

    @Override // ss8, ys8
    public final int R(Object obj) {
        bp8 bp8Var = this.a;
        ArrayList arrayList = bp8Var.c;
        HashMap hashMap = bp8Var.b;
        Object valueOf = obj instanceof f17 ? Integer.valueOf(((f17) obj).C) : obj instanceof j17 ? ((j17) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (bp8Var.e) {
            bp8Var.u0();
        }
        return indexOf;
    }

    @Override // ss8, ys8
    public final void X(int i) {
        bp8 bp8Var = this.a;
        v07 v07Var = bp8Var.N;
        un8 l0 = bp8Var.l0(i);
        if (l0 != null) {
            if (v07Var == null) {
                l0.i((j17) bp8Var.f.get(i));
                return;
            }
            vg0 imageView = l0.getImageView();
            imageView.r();
            f17 f17Var = (f17) v07Var.e.get(i);
            String str = f17Var.c;
            int i2 = f17Var.C;
            if (str != null) {
                imageView.p(str, null, fqd.L4);
                return;
            }
            if (f17Var.I == null) {
                imageView.setImageDrawable(fqd.L4);
                return;
            }
            imageView.s(f17Var.J, f17Var.K, true);
            if (!f17Var.b || f17Var.d()) {
                StringBuilder l = uwb.l(i2, "thumb://", ":");
                l.append(f17Var.I);
                imageView.p(l.toString(), null, fqd.L4);
            } else {
                StringBuilder l2 = uwb.l(i2, "vthumb://", ":");
                l2.append(f17Var.I);
                imageView.p(l2.toString(), null, fqd.L4);
            }
        }
    }

    @Override // ss8, ys8
    public final void b0(int i) {
        bp8 bp8Var = this.a;
        int childCount = bp8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bp8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                un8 un8Var = (un8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                v07 v07Var = bp8Var.N;
                if (v07Var == null ? !(intValue < 0 || intValue >= bp8Var.f.size()) : !(intValue < 0 || intValue >= v07Var.e.size())) {
                    if (intValue == i) {
                        un8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // ss8, ys8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        un8 l0 = this.a.l0(i);
        if (l0 != null) {
            return l0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // ss8, ys8
    public final boolean t() {
        bp8 bp8Var = this.a;
        bp8Var.w0.U(0, true, true);
        bp8Var.finishFragment();
        return true;
    }

    @Override // ss8, ys8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // ss8, ys8
    public final boolean w(int i) {
        bp8 bp8Var = this.a;
        ArrayList arrayList = bp8Var.f;
        HashMap hashMap = bp8Var.b;
        v07 v07Var = bp8Var.N;
        return v07Var != null ? i >= 0 && i < v07Var.e.size() && hashMap.containsKey(Integer.valueOf(((f17) v07Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((j17) arrayList.get(i)).B);
    }

    @Override // ss8, ys8
    public final boolean y() {
        return this.a.I;
    }
}
