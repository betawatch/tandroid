// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mf5 extends kc9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public ya5 h;
    public final dd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public mf5(le2 le2Var, int i, dd5 dd5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = dd5Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final void E(kd5 kd5Var, boolean z) {
        if (z) {
            if (kd5Var.getRenderer() == null) {
                kd5Var.setRenderer(ee5.c(this.f, this.h, null, null, kd5Var, kd5Var.getParticipant(), this.c, this.n));
            }
        } else if (kd5Var.getRenderer() != null) {
            kd5Var.getRenderer().setTabletGridView(null);
            kd5Var.setRenderer(null);
        }
    }

    public final int F() {
        lc9 lc9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? lc9Var.getMeasuredHeight() : size <= 4 ? lc9Var.getMeasuredHeight() / 2 : (int) (lc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ya5 ya5Var) {
        this.f = arrayList;
        this.h = ya5Var;
    }

    public final void H(lc9 lc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < lc9Var.getChildCount(); i++) {
                View childAt = lc9Var.getChildAt(i);
                if (childAt instanceof kd5) {
                    kd5 kd5Var = (kd5) childAt;
                    if (kd5Var.getParticipant() != null) {
                        E(kd5Var, z);
                    }
                }
            }
        }
    }

    public final void I(lc9 lc9Var, boolean z) {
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
            a38.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            ol.W3(lc9Var);
        }
    }

    @Override // rc9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        int i2;
        kd5 kd5Var = (kd5) od9Var.a;
        me2 participant = kd5Var.getParticipant();
        ArrayList arrayList = this.e;
        me2 me2Var = (me2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((me2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            kd5Var.a = i2;
            kd5Var.b = this;
            if (kd5Var.getMeasuredHeight() != F()) {
                kd5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            kd5Var.d = me2Var;
            if (participant == null && !participant.equals(me2Var) && kd5Var.e && kd5Var.getRenderer() != null) {
                E(kd5Var, false);
                E(kd5Var, true);
                return;
            } else {
                if (kd5Var.getRenderer() == null) {
                    kd5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        kd5Var.a = i2;
        kd5Var.b = this;
        if (kd5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        kd5Var.d = me2Var;
        if (participant == null) {
        }
        if (kd5Var.getRenderer() == null) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return new vb9(new xc5(this, viewGroup.getContext()));
    }
}
