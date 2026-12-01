// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class od8 extends lh8 {
    public final /* synthetic */ ud8 a;

    public od8(ud8 ud8Var) {
        this.a = ud8Var;
    }

    @Override // lh8, rh8
    public final int D(int i, vjc vjcVar) {
        int b0;
        boolean z;
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        ArrayList arrayList2 = ud8Var.c;
        hr6 hr6Var = ud8Var.K;
        if (hr6Var != null) {
            if (i >= 0 && i < hr6Var.e.size()) {
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                b0 = ud8Var.b0(-1, rr6Var);
                if (b0 == -1) {
                    rr6Var.s = vjcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(rr6Var.C));
                    z = true;
                } else {
                    rr6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            vr6 vr6Var = (vr6) arrayList.get(i);
            b0 = ud8Var.b0(-1, vr6Var);
            if (b0 == -1) {
                vr6Var.s = vjcVar;
                b0 = arrayList2.indexOf(vr6Var.B);
                z = true;
            } else {
                vr6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ud8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = ud8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((nc8) childAt).c(ud8Var.e ? b0 : -1, z, false);
            } else {
                i2++;
            }
        }
        ud8Var.n0(z ? 1 : 2);
        ud8Var.t0.b();
        return b0;
    }

    @Override // lh8, rh8
    public final void F() {
        ud8 ud8Var = this.a;
        int childCount = ud8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ud8Var.L.getChildAt(i);
            if (childAt instanceof nc8) {
                ((nc8) childAt).h(true);
            }
        }
    }

    @Override // lh8, rh8
    public final int G() {
        return this.a.b.size();
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        hr6 hr6Var = ud8Var.K;
        if (ud8Var.b.isEmpty()) {
            if (hr6Var != null) {
                if (i < 0 || i >= hr6Var.e.size()) {
                    return;
                }
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                rr6Var.s = vjcVar;
                ud8Var.b0(-1, rr6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                vr6 vr6Var = (vr6) arrayList.get(i);
                vr6Var.s = vjcVar;
                ud8Var.b0(-1, vr6Var);
            }
        }
        ud8Var.j0(i2, z);
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ud8 ud8Var = this.a;
        nc8 d0 = ud8Var.d0(i);
        if (d0 == null) {
            return null;
        }
        ne0 imageView = d0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        sh8 sh8Var = new sh8();
        sh8Var.b = iArr[0];
        sh8Var.c = iArr[1];
        sh8Var.d = ud8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        sh8Var.a = imageReceiver;
        sh8Var.e = imageReceiver.p();
        sh8Var.k = d0.getScale();
        d0.h(false);
        return sh8Var;
    }

    @Override // lh8, rh8
    public final int R(Object obj) {
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.c;
        HashMap hashMap = ud8Var.b;
        Object valueOf = obj instanceof rr6 ? Integer.valueOf(((rr6) obj).C) : obj instanceof vr6 ? ((vr6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (ud8Var.e) {
            ud8Var.m0();
        }
        return indexOf;
    }

    @Override // lh8, rh8
    public final void X(int i) {
        ud8 ud8Var = this.a;
        hr6 hr6Var = ud8Var.K;
        nc8 d0 = ud8Var.d0(i);
        if (d0 != null) {
            if (hr6Var == null) {
                d0.f((vr6) ud8Var.f.get(i));
                return;
            }
            ne0 imageView = d0.getImageView();
            imageView.r();
            rr6 rr6Var = (rr6) hr6Var.e.get(i);
            String str = rr6Var.c;
            int i2 = rr6Var.C;
            if (str != null) {
                imageView.p(str, null, etb.R4);
                return;
            }
            if (rr6Var.I == null) {
                imageView.setImageDrawable(etb.R4);
                return;
            }
            imageView.s(rr6Var.J, rr6Var.K, true);
            if (!rr6Var.b || rr6Var.d()) {
                StringBuilder l = nm9.l(i2, "thumb://", ":");
                l.append(rr6Var.I);
                imageView.p(l.toString(), null, etb.R4);
            } else {
                StringBuilder l2 = nm9.l(i2, "vthumb://", ":");
                l2.append(rr6Var.I);
                imageView.p(l2.toString(), null, etb.R4);
            }
        }
    }

    @Override // lh8, rh8
    public final void b0(int i) {
        ud8 ud8Var = this.a;
        int childCount = ud8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ud8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                nc8 nc8Var = (nc8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                hr6 hr6Var = ud8Var.K;
                if (hr6Var == null ? !(intValue < 0 || intValue >= ud8Var.f.size()) : !(intValue < 0 || intValue >= hr6Var.e.size())) {
                    if (intValue == i) {
                        nc8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // lh8, rh8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // lh8, rh8
    public final lq5 k(int i) {
        nc8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // lh8, rh8
    public final boolean t() {
        ud8 ud8Var = this.a;
        ud8Var.t0.s(0, true, true);
        ud8Var.finishFragment();
        return true;
    }

    @Override // lh8, rh8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // lh8, rh8
    public final boolean w(int i) {
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        HashMap hashMap = ud8Var.b;
        hr6 hr6Var = ud8Var.K;
        return hr6Var != null ? i >= 0 && i < hr6Var.e.size() && hashMap.containsKey(Integer.valueOf(((rr6) hr6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((vr6) arrayList.get(i)).B);
    }

    @Override // lh8, rh8
    public final boolean y() {
        return this.a.F;
    }
}
