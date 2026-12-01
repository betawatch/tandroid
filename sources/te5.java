// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class te5 extends sb9 {
    public yd2 c;
    public final int d;
    public ArrayList f;
    public fa5 h;
    public final jc5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public te5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.n = jc5Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void E(rc5 rc5Var, boolean z) {
        if (z) {
            if (rc5Var.getRenderer() == null) {
                rc5Var.setRenderer(ld5.c(this.f, this.h, null, null, rc5Var, rc5Var.getParticipant(), this.c, this.n));
            }
        } else if (rc5Var.getRenderer() != null) {
            rc5Var.getRenderer().setTabletGridView(null);
            rc5Var.setRenderer(null);
        }
    }

    public final int F() {
        tb9 tb9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? tb9Var.getMeasuredHeight() : size <= 4 ? tb9Var.getMeasuredHeight() / 2 : (int) (tb9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, fa5 fa5Var) {
        this.f = arrayList;
        this.h = fa5Var;
    }

    public final void H(tb9 tb9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < tb9Var.getChildCount(); i++) {
                View childAt = tb9Var.getChildAt(i);
                if (childAt instanceof rc5) {
                    rc5 rc5Var = (rc5) childAt;
                    if (rc5Var.getParticipant() != null) {
                        E(rc5Var, z);
                    }
                }
            }
        }
    }

    public final void I(tb9 tb9Var, boolean z) {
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
            k28.a(new h62(this, arrayList2, (byte) 3), true).c(this);
            gl.W3(tb9Var);
        }
    }

    @Override // bc9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        int i2;
        rc5 rc5Var = (rc5) yc9Var.a;
        zd2 participant = rc5Var.getParticipant();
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
            rc5Var.a = i2;
            rc5Var.b = this;
            if (rc5Var.getMeasuredHeight() != F()) {
                rc5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            rc5Var.d = zd2Var;
            if (participant == null && !participant.equals(zd2Var) && rc5Var.e && rc5Var.getRenderer() != null) {
                E(rc5Var, false);
                E(rc5Var, true);
                return;
            } else {
                if (rc5Var.getRenderer() == null) {
                    rc5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        rc5Var.a = i2;
        rc5Var.b = this;
        if (rc5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        rc5Var.d = zd2Var;
        if (participant == null) {
        }
        if (rc5Var.getRenderer() == null) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new db9(new dc5(this, viewGroup.getContext()));
    }
}
