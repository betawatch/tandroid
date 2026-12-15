// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fi5 extends fg9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public td5 h;
    public final xf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fi5(ze2 ze2Var, int i, xf5 xf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = xf5Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void E(eg5 eg5Var, boolean z) {
        if (z) {
            if (eg5Var.getRenderer() == null) {
                eg5Var.setRenderer(yg5.c(this.f, this.h, null, null, eg5Var, eg5Var.getParticipant(), this.c, this.n));
            }
        } else if (eg5Var.getRenderer() != null) {
            eg5Var.getRenderer().setTabletGridView(null);
            eg5Var.setRenderer(null);
        }
    }

    public final int F() {
        gg9 gg9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? gg9Var.getMeasuredHeight() : size <= 4 ? gg9Var.getMeasuredHeight() / 2 : (int) (gg9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, td5 td5Var) {
        this.f = arrayList;
        this.h = td5Var;
    }

    public final void H(gg9 gg9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < gg9Var.getChildCount(); i++) {
                View childAt = gg9Var.getChildAt(i);
                if (childAt instanceof eg5) {
                    eg5 eg5Var = (eg5) childAt;
                    if (eg5Var.getParticipant() != null) {
                        E(eg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(gg9 gg9Var, boolean z) {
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
            t68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(gg9Var);
        }
    }

    @Override // lg9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        int i2;
        eg5 eg5Var = (eg5) hh9Var.a;
        af2 participant = eg5Var.getParticipant();
        ArrayList arrayList = this.e;
        af2 af2Var = (af2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((af2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            eg5Var.a = i2;
            eg5Var.b = this;
            if (eg5Var.getMeasuredHeight() != F()) {
                eg5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            eg5Var.d = af2Var;
            if (participant == null && !participant.equals(af2Var) && eg5Var.e && eg5Var.getRenderer() != null) {
                E(eg5Var, false);
                E(eg5Var, true);
                return;
            } else {
                if (eg5Var.getRenderer() == null) {
                    eg5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        eg5Var.a = i2;
        eg5Var.b = this;
        if (eg5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        eg5Var.d = af2Var;
        if (participant == null) {
        }
        if (eg5Var.getRenderer() == null) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new qf9(new rf5(this, viewGroup.getContext()));
    }
}
