// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nd8 extends kh8 {
    public final /* synthetic */ td8 a;

    public nd8(td8 td8Var) {
        this.a = td8Var;
    }

    @Override // kh8, qh8
    public final int D(int i, sjc sjcVar) {
        int a0;
        boolean z;
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        ArrayList arrayList2 = td8Var.c;
        ir6 ir6Var = td8Var.K;
        if (ir6Var != null) {
            if (i >= 0 && i < ir6Var.e.size()) {
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                a0 = td8Var.a0(-1, sr6Var);
                if (a0 == -1) {
                    sr6Var.s = sjcVar;
                    a0 = arrayList2.indexOf(Integer.valueOf(sr6Var.C));
                    z = true;
                } else {
                    sr6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            wr6 wr6Var = (wr6) arrayList.get(i);
            a0 = td8Var.a0(-1, wr6Var);
            if (a0 == -1) {
                wr6Var.s = sjcVar;
                a0 = arrayList2.indexOf(wr6Var.B);
                z = true;
            } else {
                wr6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = td8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = td8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((mc8) childAt).c(td8Var.e ? a0 : -1, z, false);
            } else {
                i2++;
            }
        }
        td8Var.m0(z ? 1 : 2);
        td8Var.t0.b();
        return a0;
    }

    @Override // kh8, qh8
    public final void F() {
        td8 td8Var = this.a;
        int childCount = td8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = td8Var.L.getChildAt(i);
            if (childAt instanceof mc8) {
                ((mc8) childAt).h(true);
            }
        }
    }

    @Override // kh8, qh8
    public final int G() {
        return this.a.b.size();
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        ir6 ir6Var = td8Var.K;
        if (td8Var.b.isEmpty()) {
            if (ir6Var != null) {
                if (i < 0 || i >= ir6Var.e.size()) {
                    return;
                }
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                sr6Var.s = sjcVar;
                td8Var.a0(-1, sr6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                wr6 wr6Var = (wr6) arrayList.get(i);
                wr6Var.s = sjcVar;
                td8Var.a0(-1, wr6Var);
            }
        }
        td8Var.i0(i2, z);
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        td8 td8Var = this.a;
        mc8 c0 = td8Var.c0(i);
        if (c0 == null) {
            return null;
        }
        ne0 imageView = c0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        rh8 rh8Var = new rh8();
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = td8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        rh8Var.a = imageReceiver;
        rh8Var.e = imageReceiver.p();
        rh8Var.k = c0.getScale();
        c0.h(false);
        return rh8Var;
    }

    @Override // kh8, qh8
    public final int R(Object obj) {
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.c;
        HashMap hashMap = td8Var.b;
        Object valueOf = obj instanceof sr6 ? Integer.valueOf(((sr6) obj).C) : obj instanceof wr6 ? ((wr6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (td8Var.e) {
            td8Var.l0();
        }
        return indexOf;
    }

    @Override // kh8, qh8
    public final void X(int i) {
        td8 td8Var = this.a;
        ir6 ir6Var = td8Var.K;
        mc8 c0 = td8Var.c0(i);
        if (c0 != null) {
            if (ir6Var == null) {
                c0.f((wr6) td8Var.f.get(i));
                return;
            }
            ne0 imageView = c0.getImageView();
            imageView.r();
            sr6 sr6Var = (sr6) ir6Var.e.get(i);
            String str = sr6Var.c;
            int i2 = sr6Var.C;
            if (str != null) {
                imageView.p(str, null, ctb.R4);
                return;
            }
            if (sr6Var.I == null) {
                imageView.setImageDrawable(ctb.R4);
                return;
            }
            imageView.s(sr6Var.J, sr6Var.K, true);
            if (!sr6Var.b || sr6Var.d()) {
                StringBuilder l = mm9.l(i2, "thumb://", ":");
                l.append(sr6Var.I);
                imageView.p(l.toString(), null, ctb.R4);
            } else {
                StringBuilder l2 = mm9.l(i2, "vthumb://", ":");
                l2.append(sr6Var.I);
                imageView.p(l2.toString(), null, ctb.R4);
            }
        }
    }

    @Override // kh8, qh8
    public final void b0(int i) {
        td8 td8Var = this.a;
        int childCount = td8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = td8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                mc8 mc8Var = (mc8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ir6 ir6Var = td8Var.K;
                if (ir6Var == null ? !(intValue < 0 || intValue >= td8Var.f.size()) : !(intValue < 0 || intValue >= ir6Var.e.size())) {
                    if (intValue == i) {
                        mc8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // kh8, qh8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // kh8, qh8
    public final mq5 k(int i) {
        mc8 c0 = this.a.c0(i);
        if (c0 != null) {
            return c0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // kh8, qh8
    public final boolean t() {
        td8 td8Var = this.a;
        td8Var.t0.s(0, true, true);
        td8Var.finishFragment();
        return true;
    }

    @Override // kh8, qh8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // kh8, qh8
    public final boolean w(int i) {
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        HashMap hashMap = td8Var.b;
        ir6 ir6Var = td8Var.K;
        return ir6Var != null ? i >= 0 && i < ir6Var.e.size() && hashMap.containsKey(Integer.valueOf(((sr6) ir6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((wr6) arrayList.get(i)).B);
    }

    @Override // kh8, qh8
    public final boolean y() {
        return this.a.F;
    }
}
