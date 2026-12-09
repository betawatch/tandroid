// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fh5 extends gf9 {
    public ue2 c;
    public final int d;
    public ArrayList f;
    public tc5 h;
    public final xe5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fh5(ue2 ue2Var, int i, xe5 xe5Var) {
        this.c = ue2Var;
        this.d = i;
        this.n = xe5Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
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
        hf9 hf9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? hf9Var.getMeasuredHeight() : size <= 4 ? hf9Var.getMeasuredHeight() / 2 : (int) (hf9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, tc5 tc5Var) {
        this.f = arrayList;
        this.h = tc5Var;
    }

    public final void H(hf9 hf9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                View childAt = hf9Var.getChildAt(i);
                if (childAt instanceof ef5) {
                    ef5 ef5Var = (ef5) childAt;
                    if (ef5Var.getParticipant() != null) {
                        E(ef5Var, z);
                    }
                }
            }
        }
    }

    public final void I(hf9 hf9Var, boolean z) {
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
            x58.a(new d72(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(hf9Var);
        }
    }

    @Override // mf9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        int i2;
        ef5 ef5Var = (ef5) ig9Var.a;
        ve2 participant = ef5Var.getParticipant();
        ArrayList arrayList = this.e;
        ve2 ve2Var = (ve2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((ve2) arrayList.get(i)).a;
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
            ef5Var.d = ve2Var;
            if (participant == null && !participant.equals(ve2Var) && ef5Var.e && ef5Var.getRenderer() != null) {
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
        ef5Var.d = ve2Var;
        if (participant == null) {
        }
        if (ef5Var.getRenderer() == null) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new re9(new re5(this, viewGroup.getContext()));
    }
}
