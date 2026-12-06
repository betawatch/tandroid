// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bg5 extends be9 {
    public qe2 c;
    public final int d;
    public ArrayList f;
    public ob5 h;
    public final td5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public bg5(qe2 qe2Var, int i, td5 td5Var) {
        this.c = qe2Var;
        this.d = i;
        this.n = td5Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void E(ae5 ae5Var, boolean z) {
        if (z) {
            if (ae5Var.getRenderer() == null) {
                ae5Var.setRenderer(te5.c(this.f, this.h, null, null, ae5Var, ae5Var.getParticipant(), this.c, this.n));
            }
        } else if (ae5Var.getRenderer() != null) {
            ae5Var.getRenderer().setTabletGridView(null);
            ae5Var.setRenderer(null);
        }
    }

    public final int F() {
        ce9 ce9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? ce9Var.getMeasuredHeight() : size <= 4 ? ce9Var.getMeasuredHeight() / 2 : (int) (ce9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ob5 ob5Var) {
        this.f = arrayList;
        this.h = ob5Var;
    }

    public final void H(ce9 ce9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                View childAt = ce9Var.getChildAt(i);
                if (childAt instanceof ae5) {
                    ae5 ae5Var = (ae5) childAt;
                    if (ae5Var.getParticipant() != null) {
                        E(ae5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ce9 ce9Var, boolean z) {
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
            p48.a(new z62(this, arrayList2, (byte) 3), true).c(this);
            ul.X3(ce9Var);
        }
    }

    @Override // ie9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        int i2;
        ae5 ae5Var = (ae5) ef9Var.a;
        re2 participant = ae5Var.getParticipant();
        ArrayList arrayList = this.e;
        re2 re2Var = (re2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((re2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            ae5Var.a = i2;
            ae5Var.b = this;
            if (ae5Var.getMeasuredHeight() != F()) {
                ae5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            ae5Var.d = re2Var;
            if (participant == null && !participant.equals(re2Var) && ae5Var.e && ae5Var.getRenderer() != null) {
                E(ae5Var, false);
                E(ae5Var, true);
                return;
            } else {
                if (ae5Var.getRenderer() == null) {
                    ae5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ae5Var.a = i2;
        ae5Var.b = this;
        if (ae5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        ae5Var.d = re2Var;
        if (participant == null) {
        }
        if (ae5Var.getRenderer() == null) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new md9(new nd5(this, viewGroup.getContext()));
    }
}
