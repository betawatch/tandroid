// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qh8 extends ol8 {
    public final /* synthetic */ wh8 a;

    public qh8(wh8 wh8Var) {
        this.a = wh8Var;
    }

    @Override // ol8, ul8
    public final int D(int i, qoc qocVar) {
        int c0;
        boolean z;
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        ArrayList arrayList2 = wh8Var.c;
        gu6 gu6Var = wh8Var.K;
        if (gu6Var != null) {
            if (i >= 0 && i < gu6Var.e.size()) {
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                c0 = wh8Var.c0(-1, qu6Var);
                if (c0 == -1) {
                    qu6Var.s = qocVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(qu6Var.C));
                    z = true;
                } else {
                    qu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            uu6 uu6Var = (uu6) arrayList.get(i);
            c0 = wh8Var.c0(-1, uu6Var);
            if (c0 == -1) {
                uu6Var.s = qocVar;
                c0 = arrayList2.indexOf(uu6Var.B);
                z = true;
            } else {
                uu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = wh8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = wh8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((qg8) childAt).d(wh8Var.e ? c0 : -1, z, false);
            } else {
                i2++;
            }
        }
        wh8Var.o0(z ? 1 : 2);
        wh8Var.t0.h();
        return c0;
    }

    @Override // ol8, ul8
    public final void F() {
        wh8 wh8Var = this.a;
        int childCount = wh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wh8Var.L.getChildAt(i);
            if (childAt instanceof qg8) {
                ((qg8) childAt).k(true);
            }
        }
    }

    @Override // ol8, ul8
    public final int G() {
        return this.a.b.size();
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        gu6 gu6Var = wh8Var.K;
        if (wh8Var.b.isEmpty()) {
            if (gu6Var != null) {
                if (i < 0 || i >= gu6Var.e.size()) {
                    return;
                }
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                qu6Var.s = qocVar;
                wh8Var.c0(-1, qu6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                uu6 uu6Var = (uu6) arrayList.get(i);
                uu6Var.s = qocVar;
                wh8Var.c0(-1, uu6Var);
            }
        }
        wh8Var.k0(i2, z);
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wh8 wh8Var = this.a;
        qg8 e0 = wh8Var.e0(i);
        if (e0 == null) {
            return null;
        }
        mf0 imageView = e0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        vl8 vl8Var = new vl8();
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = wh8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        vl8Var.a = imageReceiver;
        vl8Var.e = imageReceiver.p();
        vl8Var.k = e0.getScale();
        e0.k(false);
        return vl8Var;
    }

    @Override // ol8, ul8
    public final int R(Object obj) {
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.c;
        HashMap hashMap = wh8Var.b;
        Object valueOf = obj instanceof qu6 ? Integer.valueOf(((qu6) obj).C) : obj instanceof uu6 ? ((uu6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (wh8Var.e) {
            wh8Var.n0();
        }
        return indexOf;
    }

    @Override // ol8, ul8
    public final void X(int i) {
        wh8 wh8Var = this.a;
        gu6 gu6Var = wh8Var.K;
        qg8 e0 = wh8Var.e0(i);
        if (e0 != null) {
            if (gu6Var == null) {
                e0.h((uu6) wh8Var.f.get(i));
                return;
            }
            mf0 imageView = e0.getImageView();
            imageView.r();
            qu6 qu6Var = (qu6) gu6Var.e.get(i);
            String str = qu6Var.c;
            int i2 = qu6Var.C;
            if (str != null) {
                imageView.p(str, null, vxb.L4);
                return;
            }
            if (qu6Var.I == null) {
                imageView.setImageDrawable(vxb.L4);
                return;
            }
            imageView.s(qu6Var.J, qu6Var.K, true);
            if (!qu6Var.b || qu6Var.d()) {
                StringBuilder l = ms9.l(i2, "thumb://", ":");
                l.append(qu6Var.I);
                imageView.p(l.toString(), null, vxb.L4);
            } else {
                StringBuilder l2 = ms9.l(i2, "vthumb://", ":");
                l2.append(qu6Var.I);
                imageView.p(l2.toString(), null, vxb.L4);
            }
        }
    }

    @Override // ol8, ul8
    public final void b0(int i) {
        wh8 wh8Var = this.a;
        int childCount = wh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                qg8 qg8Var = (qg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                gu6 gu6Var = wh8Var.K;
                if (gu6Var == null ? !(intValue < 0 || intValue >= wh8Var.f.size()) : !(intValue < 0 || intValue >= gu6Var.e.size())) {
                    if (intValue == i) {
                        qg8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // ol8, ul8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // ol8, ul8
    public final tt5 k(int i) {
        qg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // ol8, ul8
    public final boolean t() {
        wh8 wh8Var = this.a;
        wh8Var.t0.l(0, true, true);
        wh8Var.finishFragment();
        return true;
    }

    @Override // ol8, ul8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // ol8, ul8
    public final boolean w(int i) {
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        HashMap hashMap = wh8Var.b;
        gu6 gu6Var = wh8Var.K;
        return gu6Var != null ? i >= 0 && i < gu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((qu6) gu6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((uu6) arrayList.get(i)).B);
    }

    @Override // ol8, ul8
    public final boolean y() {
        return this.a.F;
    }
}
