// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tf8 extends qj8 {
    public final /* synthetic */ zf8 a;

    public tf8(zf8 zf8Var) {
        this.a = zf8Var;
    }

    @Override // qj8, wj8
    public final int D(int i, lmc lmcVar) {
        int b0;
        boolean z;
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        ArrayList arrayList2 = zf8Var.c;
        ss6 ss6Var = zf8Var.K;
        if (ss6Var != null) {
            if (i >= 0 && i < ss6Var.e.size()) {
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                b0 = zf8Var.b0(-1, ct6Var);
                if (b0 == -1) {
                    ct6Var.s = lmcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ct6Var.C));
                    z = true;
                } else {
                    ct6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            gt6 gt6Var = (gt6) arrayList.get(i);
            b0 = zf8Var.b0(-1, gt6Var);
            if (b0 == -1) {
                gt6Var.s = lmcVar;
                b0 = arrayList2.indexOf(gt6Var.B);
                z = true;
            } else {
                gt6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = zf8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = zf8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((se8) childAt).c(zf8Var.e ? b0 : -1, z, false);
            } else {
                i2++;
            }
        }
        zf8Var.n0(z ? 1 : 2);
        zf8Var.t0.g();
        return b0;
    }

    @Override // qj8, wj8
    public final void F() {
        zf8 zf8Var = this.a;
        int childCount = zf8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zf8Var.L.getChildAt(i);
            if (childAt instanceof se8) {
                ((se8) childAt).h(true);
            }
        }
    }

    @Override // qj8, wj8
    public final int G() {
        return this.a.b.size();
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        ss6 ss6Var = zf8Var.K;
        if (zf8Var.b.isEmpty()) {
            if (ss6Var != null) {
                if (i < 0 || i >= ss6Var.e.size()) {
                    return;
                }
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                ct6Var.s = lmcVar;
                zf8Var.b0(-1, ct6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                gt6 gt6Var = (gt6) arrayList.get(i);
                gt6Var.s = lmcVar;
                zf8Var.b0(-1, gt6Var);
            }
        }
        zf8Var.j0(i2, z);
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zf8 zf8Var = this.a;
        se8 d0 = zf8Var.d0(i);
        if (d0 == null) {
            return null;
        }
        gf0 imageView = d0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = zf8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        xj8Var.a = imageReceiver;
        xj8Var.e = imageReceiver.p();
        xj8Var.k = d0.getScale();
        d0.h(false);
        return xj8Var;
    }

    @Override // qj8, wj8
    public final int R(Object obj) {
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.c;
        HashMap hashMap = zf8Var.b;
        Object valueOf = obj instanceof ct6 ? Integer.valueOf(((ct6) obj).C) : obj instanceof gt6 ? ((gt6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (zf8Var.e) {
            zf8Var.m0();
        }
        return indexOf;
    }

    @Override // qj8, wj8
    public final void X(int i) {
        zf8 zf8Var = this.a;
        ss6 ss6Var = zf8Var.K;
        se8 d0 = zf8Var.d0(i);
        if (d0 != null) {
            if (ss6Var == null) {
                d0.f((gt6) zf8Var.f.get(i));
                return;
            }
            gf0 imageView = d0.getImageView();
            imageView.r();
            ct6 ct6Var = (ct6) ss6Var.e.get(i);
            String str = ct6Var.c;
            int i2 = ct6Var.C;
            if (str != null) {
                imageView.p(str, null, svb.R4);
                return;
            }
            if (ct6Var.I == null) {
                imageView.setImageDrawable(svb.R4);
                return;
            }
            imageView.s(ct6Var.J, ct6Var.K, true);
            if (!ct6Var.b || ct6Var.d()) {
                StringBuilder m = to9.m(i2, "thumb://", ":");
                m.append(ct6Var.I);
                imageView.p(m.toString(), null, svb.R4);
            } else {
                StringBuilder m2 = to9.m(i2, "vthumb://", ":");
                m2.append(ct6Var.I);
                imageView.p(m2.toString(), null, svb.R4);
            }
        }
    }

    @Override // qj8, wj8
    public final void b0(int i) {
        zf8 zf8Var = this.a;
        int childCount = zf8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zf8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                se8 se8Var = (se8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ss6 ss6Var = zf8Var.K;
                if (ss6Var == null ? !(intValue < 0 || intValue >= zf8Var.f.size()) : !(intValue < 0 || intValue >= ss6Var.e.size())) {
                    if (intValue == i) {
                        se8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // qj8, wj8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // qj8, wj8
    public final vr5 k(int i) {
        se8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // qj8, wj8
    public final boolean t() {
        zf8 zf8Var = this.a;
        zf8Var.t0.q(0, true, true);
        zf8Var.finishFragment();
        return true;
    }

    @Override // qj8, wj8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // qj8, wj8
    public final boolean w(int i) {
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        HashMap hashMap = zf8Var.b;
        ss6 ss6Var = zf8Var.K;
        return ss6Var != null ? i >= 0 && i < ss6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ct6) ss6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((gt6) arrayList.get(i)).B);
    }

    @Override // qj8, wj8
    public final boolean y() {
        return this.a.F;
    }
}
