// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kc8 extends gg8 {
    public final /* synthetic */ qc8 a;

    public kc8(qc8 qc8Var) {
        this.a = qc8Var;
    }

    @Override // gg8, mg8
    public final int D(int i, nic nicVar) {
        int a0;
        boolean z;
        qc8 qc8Var = this.a;
        ArrayList arrayList = qc8Var.f;
        ArrayList arrayList2 = qc8Var.c;
        kq6 kq6Var = qc8Var.K;
        if (kq6Var != null) {
            if (i >= 0 && i < kq6Var.e.size()) {
                uq6 uq6Var = (uq6) kq6Var.e.get(i);
                a0 = qc8Var.a0(-1, uq6Var);
                if (a0 == -1) {
                    uq6Var.s = nicVar;
                    a0 = arrayList2.indexOf(Integer.valueOf(uq6Var.C));
                    z = true;
                } else {
                    uq6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            yq6 yq6Var = (yq6) arrayList.get(i);
            a0 = qc8Var.a0(-1, yq6Var);
            if (a0 == -1) {
                yq6Var.s = nicVar;
                a0 = arrayList2.indexOf(yq6Var.B);
                z = true;
            } else {
                yq6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = qc8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = qc8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((ib8) childAt).b(qc8Var.e ? a0 : -1, z, false);
            } else {
                i2++;
            }
        }
        qc8Var.m0(z ? 1 : 2);
        qc8Var.t0.k();
        return a0;
    }

    @Override // gg8, mg8
    public final void F() {
        qc8 qc8Var = this.a;
        int childCount = qc8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qc8Var.L.getChildAt(i);
            if (childAt instanceof ib8) {
                ((ib8) childAt).g(true);
            }
        }
    }

    @Override // gg8, mg8
    public final int G() {
        return this.a.b.size();
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        qc8 qc8Var = this.a;
        ArrayList arrayList = qc8Var.f;
        kq6 kq6Var = qc8Var.K;
        if (qc8Var.b.isEmpty()) {
            if (kq6Var != null) {
                if (i < 0 || i >= kq6Var.e.size()) {
                    return;
                }
                uq6 uq6Var = (uq6) kq6Var.e.get(i);
                uq6Var.s = nicVar;
                qc8Var.a0(-1, uq6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                yq6 yq6Var = (yq6) arrayList.get(i);
                yq6Var.s = nicVar;
                qc8Var.a0(-1, yq6Var);
            }
        }
        qc8Var.i0(i2, z);
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qc8 qc8Var = this.a;
        ib8 c0 = qc8Var.c0(i);
        if (c0 == null) {
            return null;
        }
        de0 imageView = c0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = qc8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        ng8Var.a = imageReceiver;
        ng8Var.e = imageReceiver.p();
        ng8Var.k = c0.getScale();
        c0.g(false);
        return ng8Var;
    }

    @Override // gg8, mg8
    public final int R(Object obj) {
        qc8 qc8Var = this.a;
        ArrayList arrayList = qc8Var.c;
        HashMap hashMap = qc8Var.b;
        Object valueOf = obj instanceof uq6 ? Integer.valueOf(((uq6) obj).C) : obj instanceof yq6 ? ((yq6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (qc8Var.e) {
            qc8Var.l0();
        }
        return indexOf;
    }

    @Override // gg8, mg8
    public final void X(int i) {
        qc8 qc8Var = this.a;
        kq6 kq6Var = qc8Var.K;
        ib8 c0 = qc8Var.c0(i);
        if (c0 != null) {
            if (kq6Var == null) {
                c0.e((yq6) qc8Var.f.get(i));
                return;
            }
            de0 imageView = c0.getImageView();
            imageView.r();
            uq6 uq6Var = (uq6) kq6Var.e.get(i);
            String str = uq6Var.c;
            int i2 = uq6Var.C;
            if (str != null) {
                imageView.p(str, null, xrb.R4);
                return;
            }
            if (uq6Var.I == null) {
                imageView.setImageDrawable(xrb.R4);
                return;
            }
            imageView.s(uq6Var.J, uq6Var.K, true);
            if (!uq6Var.b || uq6Var.d()) {
                StringBuilder l = jl9.l(i2, "thumb://", ":");
                l.append(uq6Var.I);
                imageView.p(l.toString(), null, xrb.R4);
            } else {
                StringBuilder l2 = jl9.l(i2, "vthumb://", ":");
                l2.append(uq6Var.I);
                imageView.p(l2.toString(), null, xrb.R4);
            }
        }
    }

    @Override // gg8, mg8
    public final void b0(int i) {
        qc8 qc8Var = this.a;
        int childCount = qc8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qc8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                ib8 ib8Var = (ib8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                kq6 kq6Var = qc8Var.K;
                if (kq6Var == null ? !(intValue < 0 || intValue >= qc8Var.f.size()) : !(intValue < 0 || intValue >= kq6Var.e.size())) {
                    if (intValue == i) {
                        ib8Var.g(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // gg8, mg8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        ib8 c0 = this.a.c0(i);
        if (c0 != null) {
            return c0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // gg8, mg8
    public final boolean t() {
        qc8 qc8Var = this.a;
        qc8Var.t0.s(0, true, true);
        qc8Var.finishFragment();
        return true;
    }

    @Override // gg8, mg8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // gg8, mg8
    public final boolean w(int i) {
        qc8 qc8Var = this.a;
        ArrayList arrayList = qc8Var.f;
        HashMap hashMap = qc8Var.b;
        kq6 kq6Var = qc8Var.K;
        return kq6Var != null ? i >= 0 && i < kq6Var.e.size() && hashMap.containsKey(Integer.valueOf(((uq6) kq6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((yq6) arrayList.get(i)).B);
    }

    @Override // gg8, mg8
    public final boolean y() {
        return this.a.F;
    }
}
