// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class li5 extends jf9 {
    public ne2 c;
    public final int d;
    public ArrayList f;
    public we5 h;
    public final mg5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public li5(ne2 ne2Var, int i, mg5 mg5Var) {
        this.c = ne2Var;
        this.d = i;
        this.n = mg5Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void E(sg5 sg5Var, boolean z) {
        if (z) {
            if (sg5Var.getRenderer() == null) {
                sg5Var.setRenderer(lh5.c(this.f, this.h, null, null, sg5Var, sg5Var.getParticipant(), this.c, this.n));
            }
        } else if (sg5Var.getRenderer() != null) {
            sg5Var.getRenderer().setTabletGridView(null);
            sg5Var.setRenderer(null);
        }
    }

    public final int F() {
        kf9 kf9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? kf9Var.getMeasuredHeight() : size <= 4 ? kf9Var.getMeasuredHeight() / 2 : (int) (kf9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, we5 we5Var) {
        this.f = arrayList;
        this.h = we5Var;
    }

    public final void H(kf9 kf9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                View childAt = kf9Var.getChildAt(i);
                if (childAt instanceof sg5) {
                    sg5 sg5Var = (sg5) childAt;
                    if (sg5Var.getParticipant() != null) {
                        E(sg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(kf9 kf9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (!z) {
            arrayList.clear();
            arrayList.addAll(this.c.f);
            f();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            s2f.b(new s62(this, arrayList2, (byte) 3), true).c(this);
            nm.a4(kf9Var);
        }
    }

    @Override // of9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        int i2;
        sg5 sg5Var = (sg5) kg9Var.a;
        oe2 participant = sg5Var.getParticipant();
        ArrayList arrayList = this.e;
        oe2 oe2Var = (oe2) arrayList.get(i);
        d1c d1cVar = ((oe2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            sg5Var.a = i2;
            sg5Var.b = this;
            if (sg5Var.getMeasuredHeight() != F()) {
                sg5Var.requestLayout();
            }
            j5.a(this.d);
            cic cicVar = this.c.J;
            sg5Var.d = oe2Var;
            if (participant == null && !participant.equals(oe2Var) && sg5Var.e && sg5Var.getRenderer() != null) {
                E(sg5Var, false);
                E(sg5Var, true);
                return;
            } else {
                if (sg5Var.getRenderer() == null) {
                    sg5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        sg5Var.a = i2;
        sg5Var.b = this;
        if (sg5Var.getMeasuredHeight() != F()) {
        }
        j5.a(this.d);
        cic cicVar2 = this.c.J;
        sg5Var.d = oe2Var;
        if (participant == null) {
        }
        if (sg5Var.getRenderer() == null) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new ue9(new gg5(this, viewGroup.getContext()));
    }
}
