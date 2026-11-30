// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class db8 extends ye8 {
    public final /* synthetic */ jb8 a;

    public db8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    @Override // ye8, ef8
    public final int D(int i, fhc fhcVar) {
        int Z;
        boolean z;
        jb8 jb8Var = this.a;
        ArrayList arrayList = jb8Var.f;
        ArrayList arrayList2 = jb8Var.c;
        hp6 hp6Var = jb8Var.K;
        if (hp6Var != null) {
            if (i >= 0 && i < hp6Var.e.size()) {
                rp6 rp6Var = (rp6) hp6Var.e.get(i);
                Z = jb8Var.Z(-1, rp6Var);
                if (Z == -1) {
                    rp6Var.s = fhcVar;
                    Z = arrayList2.indexOf(Integer.valueOf(rp6Var.C));
                    z = true;
                } else {
                    rp6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            vp6 vp6Var = (vp6) arrayList.get(i);
            Z = jb8Var.Z(-1, vp6Var);
            if (Z == -1) {
                vp6Var.s = fhcVar;
                Z = arrayList2.indexOf(vp6Var.B);
                z = true;
            } else {
                vp6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = jb8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = jb8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((ba8) childAt).b(jb8Var.e ? Z : -1, z, false);
            } else {
                i2++;
            }
        }
        jb8Var.l0(z ? 1 : 2);
        jb8Var.t0.h();
        return Z;
    }

    @Override // ye8, ef8
    public final void F() {
        jb8 jb8Var = this.a;
        int childCount = jb8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = jb8Var.L.getChildAt(i);
            if (childAt instanceof ba8) {
                ((ba8) childAt).g(true);
            }
        }
    }

    @Override // ye8, ef8
    public final int G() {
        return this.a.b.size();
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        jb8 jb8Var = this.a;
        ArrayList arrayList = jb8Var.f;
        hp6 hp6Var = jb8Var.K;
        if (jb8Var.b.isEmpty()) {
            if (hp6Var != null) {
                if (i < 0 || i >= hp6Var.e.size()) {
                    return;
                }
                rp6 rp6Var = (rp6) hp6Var.e.get(i);
                rp6Var.s = fhcVar;
                jb8Var.Z(-1, rp6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                vp6 vp6Var = (vp6) arrayList.get(i);
                vp6Var.s = fhcVar;
                jb8Var.Z(-1, vp6Var);
            }
        }
        jb8Var.h0(i2, z);
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        jb8 jb8Var = this.a;
        ba8 b0 = jb8Var.b0(i);
        if (b0 == null) {
            return null;
        }
        de0 imageView = b0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = jb8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        ff8Var.a = imageReceiver;
        ff8Var.e = imageReceiver.p();
        ff8Var.k = b0.getScale();
        b0.g(false);
        return ff8Var;
    }

    @Override // ye8, ef8
    public final int R(Object obj) {
        jb8 jb8Var = this.a;
        ArrayList arrayList = jb8Var.c;
        HashMap hashMap = jb8Var.b;
        Object valueOf = obj instanceof rp6 ? Integer.valueOf(((rp6) obj).C) : obj instanceof vp6 ? ((vp6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (jb8Var.e) {
            jb8Var.k0();
        }
        return indexOf;
    }

    @Override // ye8, ef8
    public final void X(int i) {
        jb8 jb8Var = this.a;
        hp6 hp6Var = jb8Var.K;
        ba8 b0 = jb8Var.b0(i);
        if (b0 != null) {
            if (hp6Var == null) {
                b0.e((vp6) jb8Var.f.get(i));
                return;
            }
            de0 imageView = b0.getImageView();
            imageView.r();
            rp6 rp6Var = (rp6) hp6Var.e.get(i);
            String str = rp6Var.c;
            int i2 = rp6Var.C;
            String str2 = rp6Var.I;
            if (str != null) {
                imageView.p(str, null, pqb.R4);
                return;
            }
            if (str2 == null) {
                imageView.setImageDrawable(pqb.R4);
                return;
            }
            imageView.s(rp6Var.J, rp6Var.K, true);
            if (!rp6Var.b || rp6Var.d()) {
                imageView.p(a2f.d("thumb://", i2, ":", str2), null, pqb.R4);
            } else {
                imageView.p(a2f.d("vthumb://", i2, ":", str2), null, pqb.R4);
            }
        }
    }

    @Override // ye8, ef8
    public final void b0(int i) {
        jb8 jb8Var = this.a;
        int childCount = jb8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = jb8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                ba8 ba8Var = (ba8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                hp6 hp6Var = jb8Var.K;
                if (hp6Var == null ? !(intValue < 0 || intValue >= jb8Var.f.size()) : !(intValue < 0 || intValue >= hp6Var.e.size())) {
                    if (intValue == i) {
                        ba8Var.g(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // ye8, ef8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // ye8, ef8
    public final lo5 k(int i) {
        ba8 b0 = this.a.b0(i);
        if (b0 != null) {
            return b0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // ye8, ef8
    public final boolean t() {
        jb8 jb8Var = this.a;
        jb8Var.t0.C(0, true, true);
        jb8Var.finishFragment();
        return true;
    }

    @Override // ye8, ef8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // ye8, ef8
    public final boolean w(int i) {
        jb8 jb8Var = this.a;
        ArrayList arrayList = jb8Var.f;
        HashMap hashMap = jb8Var.b;
        hp6 hp6Var = jb8Var.K;
        return hp6Var != null ? i >= 0 && i < hp6Var.e.size() && hashMap.containsKey(Integer.valueOf(((rp6) hp6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((vp6) arrayList.get(i)).B);
    }

    @Override // ye8, ef8
    public final boolean y() {
        return this.a.F;
    }
}
