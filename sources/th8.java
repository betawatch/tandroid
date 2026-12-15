// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class th8 extends rl8 {
    public final /* synthetic */ zh8 a;

    public th8(zh8 zh8Var) {
        this.a = zh8Var;
    }

    @Override // rl8, xl8
    public final int D(int i, xoc xocVar) {
        int c0;
        boolean z;
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        ArrayList arrayList2 = zh8Var.c;
        iu6 iu6Var = zh8Var.K;
        if (iu6Var != null) {
            if (i >= 0 && i < iu6Var.e.size()) {
                tu6 tu6Var = (tu6) iu6Var.e.get(i);
                c0 = zh8Var.c0(-1, tu6Var);
                if (c0 == -1) {
                    tu6Var.s = xocVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(tu6Var.C));
                    z = true;
                } else {
                    tu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            xu6 xu6Var = (xu6) arrayList.get(i);
            c0 = zh8Var.c0(-1, xu6Var);
            if (c0 == -1) {
                xu6Var.s = xocVar;
                c0 = arrayList2.indexOf(xu6Var.B);
                z = true;
            } else {
                xu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = zh8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = zh8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((tg8) childAt).d(zh8Var.e ? c0 : -1, z, false);
            } else {
                i2++;
            }
        }
        zh8Var.o0(z ? 1 : 2);
        zh8Var.t0.h();
        return c0;
    }

    @Override // rl8, xl8
    public final void F() {
        zh8 zh8Var = this.a;
        int childCount = zh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zh8Var.L.getChildAt(i);
            if (childAt instanceof tg8) {
                ((tg8) childAt).k(true);
            }
        }
    }

    @Override // rl8, xl8
    public final int G() {
        return this.a.b.size();
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        iu6 iu6Var = zh8Var.K;
        if (zh8Var.b.isEmpty()) {
            if (iu6Var != null) {
                if (i < 0 || i >= iu6Var.e.size()) {
                    return;
                }
                tu6 tu6Var = (tu6) iu6Var.e.get(i);
                tu6Var.s = xocVar;
                zh8Var.c0(-1, tu6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                xu6 xu6Var = (xu6) arrayList.get(i);
                xu6Var.s = xocVar;
                zh8Var.c0(-1, xu6Var);
            }
        }
        zh8Var.k0(i2, z);
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zh8 zh8Var = this.a;
        tg8 e0 = zh8Var.e0(i);
        if (e0 == null) {
            return null;
        }
        mf0 imageView = e0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        yl8 yl8Var = new yl8();
        yl8Var.b = iArr[0];
        yl8Var.c = iArr[1];
        yl8Var.d = zh8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        yl8Var.a = imageReceiver;
        yl8Var.e = imageReceiver.p();
        yl8Var.k = e0.getScale();
        e0.k(false);
        return yl8Var;
    }

    @Override // rl8, xl8
    public final int R(Object obj) {
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.c;
        HashMap hashMap = zh8Var.b;
        Object valueOf = obj instanceof tu6 ? Integer.valueOf(((tu6) obj).C) : obj instanceof xu6 ? ((xu6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (zh8Var.e) {
            zh8Var.n0();
        }
        return indexOf;
    }

    @Override // rl8, xl8
    public final void X(int i) {
        zh8 zh8Var = this.a;
        iu6 iu6Var = zh8Var.K;
        tg8 e0 = zh8Var.e0(i);
        if (e0 != null) {
            if (iu6Var == null) {
                e0.h((xu6) zh8Var.f.get(i));
                return;
            }
            mf0 imageView = e0.getImageView();
            imageView.r();
            tu6 tu6Var = (tu6) iu6Var.e.get(i);
            String str = tu6Var.c;
            int i2 = tu6Var.C;
            if (str != null) {
                imageView.p(str, null, cyb.L4);
                return;
            }
            if (tu6Var.I == null) {
                imageView.setImageDrawable(cyb.L4);
                return;
            }
            imageView.s(tu6Var.J, tu6Var.K, true);
            if (!tu6Var.b || tu6Var.d()) {
                StringBuilder l = ps9.l(i2, "thumb://", ":");
                l.append(tu6Var.I);
                imageView.p(l.toString(), null, cyb.L4);
            } else {
                StringBuilder l2 = ps9.l(i2, "vthumb://", ":");
                l2.append(tu6Var.I);
                imageView.p(l2.toString(), null, cyb.L4);
            }
        }
    }

    @Override // rl8, xl8
    public final void b0(int i) {
        zh8 zh8Var = this.a;
        int childCount = zh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                tg8 tg8Var = (tg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                iu6 iu6Var = zh8Var.K;
                if (iu6Var == null ? !(intValue < 0 || intValue >= zh8Var.f.size()) : !(intValue < 0 || intValue >= iu6Var.e.size())) {
                    if (intValue == i) {
                        tg8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // rl8, xl8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // rl8, xl8
    public final vt5 k(int i) {
        tg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // rl8, xl8
    public final boolean t() {
        zh8 zh8Var = this.a;
        zh8Var.t0.l(0, true, true);
        zh8Var.finishFragment();
        return true;
    }

    @Override // rl8, xl8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // rl8, xl8
    public final boolean w(int i) {
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        HashMap hashMap = zh8Var.b;
        iu6 iu6Var = zh8Var.K;
        return iu6Var != null ? i >= 0 && i < iu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((tu6) iu6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((xu6) arrayList.get(i)).B);
    }

    @Override // rl8, xl8
    public final boolean y() {
        return this.a.F;
    }
}
