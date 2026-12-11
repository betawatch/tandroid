// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pg8 extends nk8 {
    public final /* synthetic */ vg8 a;

    public pg8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // nk8, uk8
    public final int D(int i, wmc wmcVar) {
        int c0;
        boolean z;
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        ArrayList arrayList2 = vg8Var.c;
        lt6 lt6Var = vg8Var.K;
        if (lt6Var != null) {
            if (i >= 0 && i < lt6Var.e.size()) {
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                c0 = vg8Var.c0(-1, vt6Var);
                if (c0 == -1) {
                    vt6Var.s = wmcVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(vt6Var.C));
                    z = true;
                } else {
                    vt6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            zt6 zt6Var = (zt6) arrayList.get(i);
            c0 = vg8Var.c0(-1, zt6Var);
            if (c0 == -1) {
                zt6Var.s = wmcVar;
                c0 = arrayList2.indexOf(zt6Var.B);
                z = true;
            } else {
                zt6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = vg8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = vg8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((of8) childAt).c(vg8Var.e ? c0 : -1, z, false);
            } else {
                i2++;
            }
        }
        vg8Var.o0(z ? 1 : 2);
        vg8Var.t0.g();
        return c0;
    }

    @Override // nk8, uk8
    public final void F() {
        vg8 vg8Var = this.a;
        int childCount = vg8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vg8Var.L.getChildAt(i);
            if (childAt instanceof of8) {
                ((of8) childAt).h(true);
            }
        }
    }

    @Override // nk8, uk8
    public final int G() {
        return this.a.b.size();
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        lt6 lt6Var = vg8Var.K;
        if (vg8Var.b.isEmpty()) {
            if (lt6Var != null) {
                if (i < 0 || i >= lt6Var.e.size()) {
                    return;
                }
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                vt6Var.s = wmcVar;
                vg8Var.c0(-1, vt6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                zt6 zt6Var = (zt6) arrayList.get(i);
                zt6Var.s = wmcVar;
                vg8Var.c0(-1, zt6Var);
            }
        }
        vg8Var.k0(i2, z);
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg8 vg8Var = this.a;
        of8 e0 = vg8Var.e0(i);
        if (e0 == null) {
            return null;
        }
        lf0 imageView = e0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        vk8 vk8Var = new vk8();
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = vg8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        vk8Var.a = imageReceiver;
        vk8Var.e = imageReceiver.p();
        vk8Var.k = e0.getScale();
        e0.h(false);
        return vk8Var;
    }

    @Override // nk8, uk8
    public final int R(Object obj) {
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.c;
        HashMap hashMap = vg8Var.b;
        Object valueOf = obj instanceof vt6 ? Integer.valueOf(((vt6) obj).C) : obj instanceof zt6 ? ((zt6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (vg8Var.e) {
            vg8Var.n0();
        }
        return indexOf;
    }

    @Override // nk8, uk8
    public final void X(int i) {
        vg8 vg8Var = this.a;
        lt6 lt6Var = vg8Var.K;
        of8 e0 = vg8Var.e0(i);
        if (e0 != null) {
            if (lt6Var == null) {
                e0.f((zt6) vg8Var.f.get(i));
                return;
            }
            lf0 imageView = e0.getImageView();
            imageView.r();
            vt6 vt6Var = (vt6) lt6Var.e.get(i);
            String str = vt6Var.c;
            int i2 = vt6Var.C;
            if (str != null) {
                imageView.p(str, null, jwb.R4);
                return;
            }
            if (vt6Var.I == null) {
                imageView.setImageDrawable(jwb.R4);
                return;
            }
            imageView.s(vt6Var.J, vt6Var.K, true);
            if (!vt6Var.b || vt6Var.d()) {
                StringBuilder m = gp9.m(i2, "thumb://", ":");
                m.append(vt6Var.I);
                imageView.p(m.toString(), null, jwb.R4);
            } else {
                StringBuilder m2 = gp9.m(i2, "vthumb://", ":");
                m2.append(vt6Var.I);
                imageView.p(m2.toString(), null, jwb.R4);
            }
        }
    }

    @Override // nk8, uk8
    public final void b0(int i) {
        vg8 vg8Var = this.a;
        int childCount = vg8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = vg8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                of8 of8Var = (of8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                lt6 lt6Var = vg8Var.K;
                if (lt6Var == null ? !(intValue < 0 || intValue >= vg8Var.f.size()) : !(intValue < 0 || intValue >= lt6Var.e.size())) {
                    if (intValue == i) {
                        of8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // nk8, uk8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // nk8, uk8
    public final ys5 k(int i) {
        of8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // nk8, uk8
    public final boolean t() {
        vg8 vg8Var = this.a;
        vg8Var.t0.q(0, true, true);
        vg8Var.finishFragment();
        return true;
    }

    @Override // nk8, uk8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // nk8, uk8
    public final boolean w(int i) {
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        HashMap hashMap = vg8Var.b;
        lt6 lt6Var = vg8Var.K;
        return lt6Var != null ? i >= 0 && i < lt6Var.e.size() && hashMap.containsKey(Integer.valueOf(((vt6) lt6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((zt6) arrayList.get(i)).B);
    }

    @Override // nk8, uk8
    public final boolean y() {
        return this.a.F;
    }
}
