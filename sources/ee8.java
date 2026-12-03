// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ee8 extends bi8 {
    public final /* synthetic */ ke8 a;

    public ee8(ke8 ke8Var) {
        this.a = ke8Var;
    }

    @Override // bi8, hi8
    public final int D(int i, pkc pkcVar) {
        int b0;
        boolean z;
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        ArrayList arrayList2 = ke8Var.c;
        cs6 cs6Var = ke8Var.K;
        if (cs6Var != null) {
            if (i >= 0 && i < cs6Var.e.size()) {
                ms6 ms6Var = (ms6) cs6Var.e.get(i);
                b0 = ke8Var.b0(-1, ms6Var);
                if (b0 == -1) {
                    ms6Var.s = pkcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ms6Var.C));
                    z = true;
                } else {
                    ms6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            qs6 qs6Var = (qs6) arrayList.get(i);
            b0 = ke8Var.b0(-1, qs6Var);
            if (b0 == -1) {
                qs6Var.s = pkcVar;
                b0 = arrayList2.indexOf(qs6Var.B);
                z = true;
            } else {
                qs6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ke8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = ke8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((dd8) childAt).c(ke8Var.e ? b0 : -1, z, false);
            } else {
                i2++;
            }
        }
        ke8Var.n0(z ? 1 : 2);
        ke8Var.t0.b();
        return b0;
    }

    @Override // bi8, hi8
    public final void F() {
        ke8 ke8Var = this.a;
        int childCount = ke8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ke8Var.L.getChildAt(i);
            if (childAt instanceof dd8) {
                ((dd8) childAt).h(true);
            }
        }
    }

    @Override // bi8, hi8
    public final int G() {
        return this.a.b.size();
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        cs6 cs6Var = ke8Var.K;
        if (ke8Var.b.isEmpty()) {
            if (cs6Var != null) {
                if (i < 0 || i >= cs6Var.e.size()) {
                    return;
                }
                ms6 ms6Var = (ms6) cs6Var.e.get(i);
                ms6Var.s = pkcVar;
                ke8Var.b0(-1, ms6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                qs6 qs6Var = (qs6) arrayList.get(i);
                qs6Var.s = pkcVar;
                ke8Var.b0(-1, qs6Var);
            }
        }
        ke8Var.j0(i2, z);
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ke8 ke8Var = this.a;
        dd8 d0 = ke8Var.d0(i);
        if (d0 == null) {
            return null;
        }
        bf0 imageView = d0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = ke8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = d0.getScale();
        d0.h(false);
        return ii8Var;
    }

    @Override // bi8, hi8
    public final int R(Object obj) {
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.c;
        HashMap hashMap = ke8Var.b;
        Object valueOf = obj instanceof ms6 ? Integer.valueOf(((ms6) obj).C) : obj instanceof qs6 ? ((qs6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (ke8Var.e) {
            ke8Var.m0();
        }
        return indexOf;
    }

    @Override // bi8, hi8
    public final void X(int i) {
        ke8 ke8Var = this.a;
        cs6 cs6Var = ke8Var.K;
        dd8 d0 = ke8Var.d0(i);
        if (d0 != null) {
            if (cs6Var == null) {
                d0.f((qs6) ke8Var.f.get(i));
                return;
            }
            bf0 imageView = d0.getImageView();
            imageView.r();
            ms6 ms6Var = (ms6) cs6Var.e.get(i);
            String str = ms6Var.c;
            int i2 = ms6Var.C;
            if (str != null) {
                imageView.p(str, null, wtb.R4);
                return;
            }
            if (ms6Var.I == null) {
                imageView.setImageDrawable(wtb.R4);
                return;
            }
            imageView.s(ms6Var.J, ms6Var.K, true);
            if (!ms6Var.b || ms6Var.d()) {
                StringBuilder l = ep9.l(i2, "thumb://", ":");
                l.append(ms6Var.I);
                imageView.p(l.toString(), null, wtb.R4);
            } else {
                StringBuilder l2 = ep9.l(i2, "vthumb://", ":");
                l2.append(ms6Var.I);
                imageView.p(l2.toString(), null, wtb.R4);
            }
        }
    }

    @Override // bi8, hi8
    public final void b0(int i) {
        ke8 ke8Var = this.a;
        int childCount = ke8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ke8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                dd8 dd8Var = (dd8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                cs6 cs6Var = ke8Var.K;
                if (cs6Var == null ? !(intValue < 0 || intValue >= ke8Var.f.size()) : !(intValue < 0 || intValue >= cs6Var.e.size())) {
                    if (intValue == i) {
                        dd8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // bi8, hi8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        dd8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // bi8, hi8
    public final boolean t() {
        ke8 ke8Var = this.a;
        ke8Var.t0.s(0, true, true);
        ke8Var.finishFragment();
        return true;
    }

    @Override // bi8, hi8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // bi8, hi8
    public final boolean w(int i) {
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        HashMap hashMap = ke8Var.b;
        cs6 cs6Var = ke8Var.K;
        return cs6Var != null ? i >= 0 && i < cs6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ms6) cs6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((qs6) arrayList.get(i)).B);
    }

    @Override // bi8, hi8
    public final boolean y() {
        return this.a.F;
    }
}
