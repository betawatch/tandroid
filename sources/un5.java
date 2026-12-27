// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class un5 extends on9 {
    public vg2 c;
    public final int d;
    public ArrayList f;
    public ij5 h;
    public final nl5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public un5(vg2 vg2Var, int i, nl5 nl5Var) {
        this.c = vg2Var;
        this.d = i;
        this.n = nl5Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final void E(ul5 ul5Var, boolean z) {
        if (z) {
            if (ul5Var.getRenderer() == null) {
                ul5Var.setRenderer(nm5.c(this.f, this.h, null, null, ul5Var, ul5Var.getParticipant(), this.c, this.n));
            }
        } else if (ul5Var.getRenderer() != null) {
            ul5Var.getRenderer().setTabletGridView(null);
            ul5Var.setRenderer(null);
        }
    }

    public final int F() {
        pn9 pn9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? pn9Var.getMeasuredHeight() : size <= 4 ? pn9Var.getMeasuredHeight() / 2 : (int) (pn9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ij5 ij5Var) {
        this.f = arrayList;
        this.h = ij5Var;
    }

    public final void H(pn9 pn9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < pn9Var.getChildCount(); i++) {
                View childAt = pn9Var.getChildAt(i);
                if (childAt instanceof ul5) {
                    ul5 ul5Var = (ul5) childAt;
                    if (ul5Var.getParticipant() != null) {
                        E(ul5Var, z);
                    }
                }
            }
        }
    }

    public final void I(pn9 pn9Var, boolean z) {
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
            oae.b(new r82(this, arrayList2, (byte) 3), true).c(this);
            an.a4(pn9Var);
        }
    }

    @Override // un9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        int i2;
        ul5 ul5Var = (ul5) qo9Var.a;
        wg2 participant = ul5Var.getParticipant();
        ArrayList arrayList = this.e;
        wg2 wg2Var = (wg2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((wg2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            ul5Var.a = i2;
            ul5Var.b = this;
            if (ul5Var.getMeasuredHeight() != F()) {
                ul5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            ul5Var.d = wg2Var;
            if (participant == null && !participant.equals(wg2Var) && ul5Var.e && ul5Var.getRenderer() != null) {
                E(ul5Var, false);
                E(ul5Var, true);
                return;
            } else {
                if (ul5Var.getRenderer() == null) {
                    ul5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ul5Var.a = i2;
        ul5Var.b = this;
        if (ul5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        ul5Var.d = wg2Var;
        if (participant == null) {
        }
        if (ul5Var.getRenderer() == null) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new hl5(this, viewGroup.getContext()));
    }
}
