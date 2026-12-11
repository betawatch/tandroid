// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fh5 extends xe9 {
    public te2 c;
    public final int d;
    public ArrayList f;
    public tc5 h;
    public final xe5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fh5(te2 te2Var, int i, xe5 xe5Var) {
        this.c = te2Var;
        this.d = i;
        this.n = xe5Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final void E(ef5 ef5Var, boolean z) {
        if (z) {
            if (ef5Var.getRenderer() == null) {
                ef5Var.setRenderer(yf5.c(this.f, this.h, null, null, ef5Var, ef5Var.getParticipant(), this.c, this.n));
            }
        } else if (ef5Var.getRenderer() != null) {
            ef5Var.getRenderer().setTabletGridView(null);
            ef5Var.setRenderer(null);
        }
    }

    public final int F() {
        ye9 ye9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? ye9Var.getMeasuredHeight() : size <= 4 ? ye9Var.getMeasuredHeight() / 2 : (int) (ye9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, tc5 tc5Var) {
        this.f = arrayList;
        this.h = tc5Var;
    }

    public final void H(ye9 ye9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ye9Var.getChildCount(); i++) {
                View childAt = ye9Var.getChildAt(i);
                if (childAt instanceof ef5) {
                    ef5 ef5Var = (ef5) childAt;
                    if (ef5Var.getParticipant() != null) {
                        E(ef5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ye9 ye9Var, boolean z) {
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
            m58.a(new a72(this, arrayList2, (byte) 4), true).c(this);
            am.Y3(ye9Var);
        }
    }

    @Override // df9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        int i2;
        ef5 ef5Var = (ef5) zf9Var.a;
        ue2 participant = ef5Var.getParticipant();
        ArrayList arrayList = this.e;
        ue2 ue2Var = (ue2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((ue2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            ef5Var.a = i2;
            ef5Var.b = this;
            if (ef5Var.getMeasuredHeight() != F()) {
                ef5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            ef5Var.d = ue2Var;
            if (participant == null && !participant.equals(ue2Var) && ef5Var.e && ef5Var.getRenderer() != null) {
                E(ef5Var, false);
                E(ef5Var, true);
                return;
            } else {
                if (ef5Var.getRenderer() == null) {
                    ef5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ef5Var.a = i2;
        ef5Var.b = this;
        if (ef5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        ef5Var.d = ue2Var;
        if (participant == null) {
        }
        if (ef5Var.getRenderer() == null) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new re5(this, viewGroup.getContext()));
    }
}
