// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nf5 extends lc9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public za5 h;
    public final ed5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public nf5(le2 le2Var, int i, ed5 ed5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = ed5Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(ld5 ld5Var, boolean z) {
        if (z) {
            if (ld5Var.getRenderer() == null) {
                ld5Var.setRenderer(fe5.c(this.f, this.h, null, null, ld5Var, ld5Var.getParticipant(), this.c, this.n));
            }
        } else if (ld5Var.getRenderer() != null) {
            ld5Var.getRenderer().setTabletGridView(null);
            ld5Var.setRenderer(null);
        }
    }

    public final int F() {
        mc9 mc9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? mc9Var.getMeasuredHeight() : size <= 4 ? mc9Var.getMeasuredHeight() / 2 : (int) (mc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, za5 za5Var) {
        this.f = arrayList;
        this.h = za5Var;
    }

    public final void H(mc9 mc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof ld5) {
                    ld5 ld5Var = (ld5) childAt;
                    if (ld5Var.getParticipant() != null) {
                        E(ld5Var, z);
                    }
                }
            }
        }
    }

    public final void I(mc9 mc9Var, boolean z) {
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
            b38.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            ol.W3(mc9Var);
        }
    }

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        int i2;
        ld5 ld5Var = (ld5) pd9Var.a;
        me2 participant = ld5Var.getParticipant();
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
            ld5Var.a = i2;
            ld5Var.b = this;
            if (ld5Var.getMeasuredHeight() != F()) {
                ld5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            ld5Var.d = me2Var;
            if (participant == null && !participant.equals(me2Var) && ld5Var.e && ld5Var.getRenderer() != null) {
                E(ld5Var, false);
                E(ld5Var, true);
                return;
            } else {
                if (ld5Var.getRenderer() == null) {
                    ld5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ld5Var.a = i2;
        ld5Var.b = this;
        if (ld5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        ld5Var.d = me2Var;
        if (participant == null) {
        }
        if (ld5Var.getRenderer() == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new yc5(this, viewGroup.getContext()));
    }
}
