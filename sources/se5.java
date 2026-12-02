// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class se5 extends tb9 {
    public yd2 c;
    public final int d;
    public ArrayList f;
    public ea5 h;
    public final jc5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public se5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.n = jc5Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public final void E(qc5 qc5Var, boolean z) {
        if (z) {
            if (qc5Var.getRenderer() == null) {
                qc5Var.setRenderer(kd5.c(this.f, this.h, null, null, qc5Var, qc5Var.getParticipant(), this.c, this.n));
            }
        } else if (qc5Var.getRenderer() != null) {
            qc5Var.getRenderer().setTabletGridView(null);
            qc5Var.setRenderer(null);
        }
    }

    public final int F() {
        ub9 ub9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? ub9Var.getMeasuredHeight() : size <= 4 ? ub9Var.getMeasuredHeight() / 2 : (int) (ub9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ea5 ea5Var) {
        this.f = arrayList;
        this.h = ea5Var;
    }

    public final void H(ub9 ub9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ub9Var.getChildCount(); i++) {
                View childAt = ub9Var.getChildAt(i);
                if (childAt instanceof qc5) {
                    qc5 qc5Var = (qc5) childAt;
                    if (qc5Var.getParticipant() != null) {
                        E(qc5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ub9 ub9Var, boolean z) {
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
            l28.a(new h62(this, arrayList2, (byte) 3), true).c(this);
            gl.W3(ub9Var);
        }
    }

    @Override // cc9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        int i2;
        qc5 qc5Var = (qc5) zc9Var.a;
        zd2 participant = qc5Var.getParticipant();
        ArrayList arrayList = this.e;
        zd2 zd2Var = (zd2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((zd2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            qc5Var.a = i2;
            qc5Var.b = this;
            if (qc5Var.getMeasuredHeight() != F()) {
                qc5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            qc5Var.d = zd2Var;
            if (participant == null && !participant.equals(zd2Var) && qc5Var.e && qc5Var.getRenderer() != null) {
                E(qc5Var, false);
                E(qc5Var, true);
                return;
            } else {
                if (qc5Var.getRenderer() == null) {
                    qc5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        qc5Var.a = i2;
        qc5Var.b = this;
        if (qc5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        qc5Var.d = zd2Var;
        if (participant == null) {
        }
        if (qc5Var.getRenderer() == null) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new dc5(this, viewGroup.getContext()));
    }
}
