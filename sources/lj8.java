// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lj8 extends kn8 {
    public final /* synthetic */ rj8 a;

    public lj8(rj8 rj8Var) {
        this.a = rj8Var;
    }

    @Override // kn8, qn8
    public final int D(int i, fsc fscVar) {
        int b0;
        boolean z;
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        ArrayList arrayList2 = rj8Var.c;
        mv6 mv6Var = rj8Var.K;
        if (mv6Var != null) {
            if (i >= 0 && i < mv6Var.e.size()) {
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                b0 = rj8Var.b0(-1, xv6Var);
                if (b0 == -1) {
                    xv6Var.s = fscVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(xv6Var.C));
                    z = true;
                } else {
                    xv6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            bw6 bw6Var = (bw6) arrayList.get(i);
            b0 = rj8Var.b0(-1, bw6Var);
            if (b0 == -1) {
                bw6Var.s = fscVar;
                b0 = arrayList2.indexOf(bw6Var.B);
                z = true;
            } else {
                bw6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = rj8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = rj8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((li8) childAt).e(rj8Var.e ? b0 : -1, z, false);
            } else {
                i2++;
            }
        }
        rj8Var.n0(z ? 1 : 2);
        rj8Var.t0.h();
        return b0;
    }

    @Override // kn8, qn8
    public final void F() {
        rj8 rj8Var = this.a;
        int childCount = rj8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rj8Var.L.getChildAt(i);
            if (childAt instanceof li8) {
                ((li8) childAt).k(true);
            }
        }
    }

    @Override // kn8, qn8
    public final int G() {
        return this.a.b.size();
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        mv6 mv6Var = rj8Var.K;
        if (rj8Var.b.isEmpty()) {
            if (mv6Var != null) {
                if (i < 0 || i >= mv6Var.e.size()) {
                    return;
                }
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                xv6Var.s = fscVar;
                rj8Var.b0(-1, xv6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                bw6 bw6Var = (bw6) arrayList.get(i);
                bw6Var.s = fscVar;
                rj8Var.b0(-1, bw6Var);
            }
        }
        rj8Var.j0(i2, z);
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rj8 rj8Var = this.a;
        li8 d0 = rj8Var.d0(i);
        if (d0 == null) {
            return null;
        }
        mf0 imageView = d0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = rj8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        rn8Var.k = d0.getScale();
        d0.k(false);
        return rn8Var;
    }

    @Override // kn8, qn8
    public final int R(Object obj) {
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.c;
        HashMap hashMap = rj8Var.b;
        Object valueOf = obj instanceof xv6 ? Integer.valueOf(((xv6) obj).C) : obj instanceof bw6 ? ((bw6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (rj8Var.e) {
            rj8Var.m0();
        }
        return indexOf;
    }

    @Override // kn8, qn8
    public final void X(int i) {
        rj8 rj8Var = this.a;
        mv6 mv6Var = rj8Var.K;
        li8 d0 = rj8Var.d0(i);
        if (d0 != null) {
            if (mv6Var == null) {
                d0.i((bw6) rj8Var.f.get(i));
                return;
            }
            mf0 imageView = d0.getImageView();
            imageView.r();
            xv6 xv6Var = (xv6) mv6Var.e.get(i);
            String str = xv6Var.c;
            int i2 = xv6Var.C;
            if (str != null) {
                imageView.p(str, null, p0c.L4);
                return;
            }
            if (xv6Var.I == null) {
                imageView.setImageDrawable(p0c.L4);
                return;
            }
            imageView.s(xv6Var.J, xv6Var.K, true);
            if (!xv6Var.b || xv6Var.d()) {
                StringBuilder m = nu9.m(i2, "thumb://", ":");
                m.append(xv6Var.I);
                imageView.p(m.toString(), null, p0c.L4);
            } else {
                StringBuilder m2 = nu9.m(i2, "vthumb://", ":");
                m2.append(xv6Var.I);
                imageView.p(m2.toString(), null, p0c.L4);
            }
        }
    }

    @Override // kn8, qn8
    public final void b0(int i) {
        rj8 rj8Var = this.a;
        int childCount = rj8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rj8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                li8 li8Var = (li8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                mv6 mv6Var = rj8Var.K;
                if (mv6Var == null ? !(intValue < 0 || intValue >= rj8Var.f.size()) : !(intValue < 0 || intValue >= mv6Var.e.size())) {
                    if (intValue == i) {
                        li8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // kn8, qn8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // kn8, qn8
    public final iu5 k(int i) {
        li8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // kn8, qn8
    public final boolean t() {
        rj8 rj8Var = this.a;
        rj8Var.t0.q(0, true, true);
        rj8Var.finishFragment();
        return true;
    }

    @Override // kn8, qn8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // kn8, qn8
    public final boolean w(int i) {
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        HashMap hashMap = rj8Var.b;
        mv6 mv6Var = rj8Var.K;
        return mv6Var != null ? i >= 0 && i < mv6Var.e.size() && hashMap.containsKey(Integer.valueOf(((xv6) mv6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((bw6) arrayList.get(i)).B);
    }

    @Override // kn8, qn8
    public final boolean y() {
        return this.a.F;
    }
}
