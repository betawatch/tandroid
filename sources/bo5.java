// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bo5 extends tn9 {
    public dh2 c;
    public final int d;
    public ArrayList f;
    public pj5 h;
    public final ul5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public bo5(dh2 dh2Var, int i, ul5 ul5Var) {
        this.c = dh2Var;
        this.d = i;
        this.n = ul5Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E(bm5 bm5Var, boolean z) {
        if (z) {
            if (bm5Var.getRenderer() == null) {
                bm5Var.setRenderer(um5.c(this.f, this.h, null, null, bm5Var, bm5Var.getParticipant(), this.c, this.n));
            }
        } else if (bm5Var.getRenderer() != null) {
            bm5Var.getRenderer().setTabletGridView(null);
            bm5Var.setRenderer(null);
        }
    }

    public final int F() {
        un9 un9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? un9Var.getMeasuredHeight() : size <= 4 ? un9Var.getMeasuredHeight() / 2 : (int) (un9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, pj5 pj5Var) {
        this.f = arrayList;
        this.h = pj5Var;
    }

    public final void H(un9 un9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                View childAt = un9Var.getChildAt(i);
                if (childAt instanceof bm5) {
                    bm5 bm5Var = (bm5) childAt;
                    if (bm5Var.getParticipant() != null) {
                        E(bm5Var, z);
                    }
                }
            }
        }
    }

    public final void I(un9 un9Var, boolean z) {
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
            wd8.a(new x82(this, arrayList2, (byte) 4), true).c(this);
            cn.Z3(un9Var);
        }
    }

    @Override // zn9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        int i2;
        bm5 bm5Var = (bm5) vo9Var.a;
        eh2 participant = bm5Var.getParticipant();
        ArrayList arrayList = this.e;
        eh2 eh2Var = (eh2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((eh2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            bm5Var.a = i2;
            bm5Var.b = this;
            if (bm5Var.getMeasuredHeight() != F()) {
                bm5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            bm5Var.d = eh2Var;
            if (participant == null && !participant.equals(eh2Var) && bm5Var.e && bm5Var.getRenderer() != null) {
                E(bm5Var, false);
                E(bm5Var, true);
                return;
            } else {
                if (bm5Var.getRenderer() == null) {
                    bm5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        bm5Var.a = i2;
        bm5Var.b = this;
        if (bm5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        bm5Var.d = eh2Var;
        if (participant == null) {
        }
        if (bm5Var.getRenderer() == null) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(new ol5(this, viewGroup.getContext()));
    }
}
