// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class up8 extends st8 {
    public final /* synthetic */ bq8 a;

    public up8(bq8 bq8Var) {
        this.a = bq8Var;
    }

    @Override // st8, yt8
    public final int D(int i, sje sjeVar) {
        int j0;
        boolean z;
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        ArrayList arrayList2 = bq8Var.c;
        j17 j17Var = bq8Var.N;
        if (j17Var != null) {
            if (i >= 0 && i < j17Var.e.size()) {
                t17 t17Var = (t17) j17Var.e.get(i);
                j0 = bq8Var.j0(-1, t17Var);
                if (j0 == -1) {
                    t17Var.s = sjeVar;
                    j0 = arrayList2.indexOf(Integer.valueOf(t17Var.C));
                    z = true;
                } else {
                    t17Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            x17 x17Var = (x17) arrayList.get(i);
            j0 = bq8Var.j0(-1, x17Var);
            if (j0 == -1) {
                x17Var.s = sjeVar;
                j0 = arrayList2.indexOf(x17Var.B);
                z = true;
            } else {
                x17Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = bq8Var.O.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = bq8Var.O.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((uo8) childAt).e(bq8Var.e ? j0 : -1, z, false);
            } else {
                i2++;
            }
        }
        bq8Var.v0(z ? 1 : 2);
        bq8Var.w0.u();
        return j0;
    }

    @Override // st8, yt8
    public final void F() {
        bq8 bq8Var = this.a;
        int childCount = bq8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bq8Var.O.getChildAt(i);
            if (childAt instanceof uo8) {
                ((uo8) childAt).k(true);
            }
        }
    }

    @Override // st8, yt8
    public final int G() {
        return this.a.b.size();
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        j17 j17Var = bq8Var.N;
        if (bq8Var.b.isEmpty()) {
            if (j17Var != null) {
                if (i < 0 || i >= j17Var.e.size()) {
                    return;
                }
                t17 t17Var = (t17) j17Var.e.get(i);
                t17Var.s = sjeVar;
                bq8Var.j0(-1, t17Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                x17 x17Var = (x17) arrayList.get(i);
                x17Var.s = sjeVar;
                bq8Var.j0(-1, x17Var);
            }
        }
        bq8Var.r0(i2, z);
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bq8 bq8Var = this.a;
        uo8 l0 = bq8Var.l0(i);
        if (l0 == null) {
            return null;
        }
        vg0 imageView = l0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = bq8Var.O;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        zt8Var.a = imageReceiver;
        zt8Var.e = imageReceiver.o();
        zt8Var.k = l0.getScale();
        l0.k(false);
        return zt8Var;
    }

    @Override // st8, yt8
    public final int R(Object obj) {
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.c;
        HashMap hashMap = bq8Var.b;
        Object valueOf = obj instanceof t17 ? Integer.valueOf(((t17) obj).C) : obj instanceof x17 ? ((x17) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (bq8Var.e) {
            bq8Var.u0();
        }
        return indexOf;
    }

    @Override // st8, yt8
    public final void X(int i) {
        bq8 bq8Var = this.a;
        j17 j17Var = bq8Var.N;
        uo8 l0 = bq8Var.l0(i);
        if (l0 != null) {
            if (j17Var == null) {
                l0.i((x17) bq8Var.f.get(i));
                return;
            }
            vg0 imageView = l0.getImageView();
            imageView.r();
            t17 t17Var = (t17) j17Var.e.get(i);
            String str = t17Var.c;
            int i2 = t17Var.C;
            if (str != null) {
                imageView.p(str, null, ord.L4);
                return;
            }
            if (t17Var.I == null) {
                imageView.setImageDrawable(ord.L4);
                return;
            }
            imageView.s(t17Var.J, t17Var.K, true);
            if (!t17Var.b || t17Var.d()) {
                StringBuilder l = ayb.l(i2, "thumb://", ":");
                l.append(t17Var.I);
                imageView.p(l.toString(), null, ord.L4);
            } else {
                StringBuilder l2 = ayb.l(i2, "vthumb://", ":");
                l2.append(t17Var.I);
                imageView.p(l2.toString(), null, ord.L4);
            }
        }
    }

    @Override // st8, yt8
    public final void b0(int i) {
        bq8 bq8Var = this.a;
        int childCount = bq8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bq8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                uo8 uo8Var = (uo8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                j17 j17Var = bq8Var.N;
                if (j17Var == null ? !(intValue < 0 || intValue >= bq8Var.f.size()) : !(intValue < 0 || intValue >= j17Var.e.size())) {
                    if (intValue == i) {
                        uo8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // st8, yt8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        uo8 l0 = this.a.l0(i);
        if (l0 != null) {
            return l0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // st8, yt8
    public final boolean t() {
        bq8 bq8Var = this.a;
        bq8Var.w0.U(0, true, true);
        bq8Var.finishFragment();
        return true;
    }

    @Override // st8, yt8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // st8, yt8
    public final boolean w(int i) {
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        HashMap hashMap = bq8Var.b;
        j17 j17Var = bq8Var.N;
        return j17Var != null ? i >= 0 && i < j17Var.e.size() && hashMap.containsKey(Integer.valueOf(((t17) j17Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((x17) arrayList.get(i)).B);
    }

    @Override // st8, yt8
    public final boolean y() {
        return this.a.I;
    }
}
