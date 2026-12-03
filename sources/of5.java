// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class of5 extends lc9 {
    public me2 c;
    public final int d;
    public ArrayList f;
    public ab5 h;
    public final fd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public of5(me2 me2Var, int i, fd5 fd5Var) {
        this.c = me2Var;
        this.d = i;
        this.n = fd5Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(md5 md5Var, boolean z) {
        if (z) {
            if (md5Var.getRenderer() == null) {
                md5Var.setRenderer(ge5.c(this.f, this.h, null, null, md5Var, md5Var.getParticipant(), this.c, this.n));
            }
        } else if (md5Var.getRenderer() != null) {
            md5Var.getRenderer().setTabletGridView(null);
            md5Var.setRenderer(null);
        }
    }

    public final int F() {
        mc9 mc9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? mc9Var.getMeasuredHeight() : size <= 4 ? mc9Var.getMeasuredHeight() / 2 : (int) (mc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ab5 ab5Var) {
        this.f = arrayList;
        this.h = ab5Var;
    }

    public final void H(mc9 mc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof md5) {
                    md5 md5Var = (md5) childAt;
                    if (md5Var.getParticipant() != null) {
                        E(md5Var, z);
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
            b38.a(new v62(this, arrayList2, (byte) 3), true).c(this);
            pl.X3(mc9Var);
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
        md5 md5Var = (md5) pd9Var.a;
        ne2 participant = md5Var.getParticipant();
        ArrayList arrayList = this.e;
        ne2 ne2Var = (ne2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((ne2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            md5Var.a = i2;
            md5Var.b = this;
            if (md5Var.getMeasuredHeight() != F()) {
                md5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            md5Var.d = ne2Var;
            if (participant == null && !participant.equals(ne2Var) && md5Var.e && md5Var.getRenderer() != null) {
                E(md5Var, false);
                E(md5Var, true);
                return;
            } else {
                if (md5Var.getRenderer() == null) {
                    md5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        md5Var.a = i2;
        md5Var.b = this;
        if (md5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        md5Var.d = ne2Var;
        if (participant == null) {
        }
        if (md5Var.getRenderer() == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new zc5(this, viewGroup.getContext()));
    }
}
