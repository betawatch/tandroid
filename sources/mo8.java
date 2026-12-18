// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mo8 extends js8 {
    public final /* synthetic */ so8 a;

    public mo8(so8 so8Var) {
        this.a = so8Var;
    }

    @Override // js8, ps8
    public final int D(int i, byc bycVar) {
        int i0;
        boolean z;
        so8 so8Var = this.a;
        ArrayList arrayList = so8Var.f;
        ArrayList arrayList2 = so8Var.c;
        f07 f07Var = so8Var.N;
        if (f07Var != null) {
            if (i >= 0 && i < f07Var.e.size()) {
                p07 p07Var = (p07) f07Var.e.get(i);
                i0 = so8Var.i0(-1, p07Var);
                if (i0 == -1) {
                    p07Var.s = bycVar;
                    i0 = arrayList2.indexOf(Integer.valueOf(p07Var.C));
                    z = true;
                } else {
                    p07Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            t07 t07Var = (t07) arrayList.get(i);
            i0 = so8Var.i0(-1, t07Var);
            if (i0 == -1) {
                t07Var.s = bycVar;
                i0 = arrayList2.indexOf(t07Var.B);
                z = true;
            } else {
                t07Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = so8Var.O.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = so8Var.O.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((mn8) childAt).e(so8Var.e ? i0 : -1, z, false);
            } else {
                i2++;
            }
        }
        so8Var.u0(z ? 1 : 2);
        so8Var.w0.q();
        return i0;
    }

    @Override // js8, ps8
    public final void F() {
        so8 so8Var = this.a;
        int childCount = so8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = so8Var.O.getChildAt(i);
            if (childAt instanceof mn8) {
                ((mn8) childAt).k(true);
            }
        }
    }

    @Override // js8, ps8
    public final int G() {
        return this.a.b.size();
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        so8 so8Var = this.a;
        ArrayList arrayList = so8Var.f;
        f07 f07Var = so8Var.N;
        if (so8Var.b.isEmpty()) {
            if (f07Var != null) {
                if (i < 0 || i >= f07Var.e.size()) {
                    return;
                }
                p07 p07Var = (p07) f07Var.e.get(i);
                p07Var.s = bycVar;
                so8Var.i0(-1, p07Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                t07 t07Var = (t07) arrayList.get(i);
                t07Var.s = bycVar;
                so8Var.i0(-1, t07Var);
            }
        }
        so8Var.q0(i2, z);
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        so8 so8Var = this.a;
        mn8 k0 = so8Var.k0(i);
        if (k0 == null) {
            return null;
        }
        xf0 imageView = k0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = so8Var.O;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        qs8Var.a = imageReceiver;
        qs8Var.e = imageReceiver.o();
        qs8Var.k = k0.getScale();
        k0.k(false);
        return qs8Var;
    }

    @Override // js8, ps8
    public final int R(Object obj) {
        so8 so8Var = this.a;
        ArrayList arrayList = so8Var.c;
        HashMap hashMap = so8Var.b;
        Object valueOf = obj instanceof p07 ? Integer.valueOf(((p07) obj).C) : obj instanceof t07 ? ((t07) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (so8Var.e) {
            so8Var.t0();
        }
        return indexOf;
    }

    @Override // js8, ps8
    public final void X(int i) {
        so8 so8Var = this.a;
        f07 f07Var = so8Var.N;
        mn8 k0 = so8Var.k0(i);
        if (k0 != null) {
            if (f07Var == null) {
                k0.i((t07) so8Var.f.get(i));
                return;
            }
            xf0 imageView = k0.getImageView();
            imageView.r();
            p07 p07Var = (p07) f07Var.e.get(i);
            String str = p07Var.c;
            int i2 = p07Var.C;
            if (str != null) {
                imageView.p(str, null, j6c.L4);
                return;
            }
            if (p07Var.I == null) {
                imageView.setImageDrawable(j6c.L4);
                return;
            }
            imageView.s(p07Var.J, p07Var.K, true);
            if (!p07Var.b || p07Var.d()) {
                StringBuilder m = le9.m(i2, "thumb://", ":");
                m.append(p07Var.I);
                imageView.p(m.toString(), null, j6c.L4);
            } else {
                StringBuilder m2 = le9.m(i2, "vthumb://", ":");
                m2.append(p07Var.I);
                imageView.p(m2.toString(), null, j6c.L4);
            }
        }
    }

    @Override // js8, ps8
    public final void b0(int i) {
        so8 so8Var = this.a;
        int childCount = so8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = so8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                mn8 mn8Var = (mn8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                f07 f07Var = so8Var.N;
                if (f07Var == null ? !(intValue < 0 || intValue >= so8Var.f.size()) : !(intValue < 0 || intValue >= f07Var.e.size())) {
                    if (intValue == i) {
                        mn8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // js8, ps8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // js8, ps8
    public final sy5 k(int i) {
        mn8 k0 = this.a.k0(i);
        if (k0 != null) {
            return k0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // js8, ps8
    public final boolean t() {
        so8 so8Var = this.a;
        so8Var.w0.N(0, true, true);
        so8Var.finishFragment();
        return true;
    }

    @Override // js8, ps8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // js8, ps8
    public final boolean w(int i) {
        so8 so8Var = this.a;
        ArrayList arrayList = so8Var.f;
        HashMap hashMap = so8Var.b;
        f07 f07Var = so8Var.N;
        return f07Var != null ? i >= 0 && i < f07Var.e.size() && hashMap.containsKey(Integer.valueOf(((p07) f07Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((t07) arrayList.get(i)).B);
    }

    @Override // js8, ps8
    public final boolean y() {
        return this.a.I;
    }
}
