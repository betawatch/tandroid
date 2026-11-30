// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qc5 extends k99 {
    public dd2 c;
    public final int d;
    public ArrayList f;
    public d85 h;
    public final ha5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public qc5(dd2 dd2Var, int i, ha5 ha5Var) {
        this.c = dd2Var;
        this.d = i;
        this.n = ha5Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void E(oa5 oa5Var, boolean z) {
        if (z) {
            if (oa5Var.getRenderer() == null) {
                oa5Var.setRenderer(hb5.c(this.f, this.h, null, null, oa5Var, oa5Var.getParticipant(), this.c, this.n));
            }
        } else if (oa5Var.getRenderer() != null) {
            oa5Var.getRenderer().setTabletGridView(null);
            oa5Var.setRenderer(null);
        }
    }

    public final int F() {
        l99 l99Var = this.n.f4;
        int size = this.e.size();
        return size <= 1 ? l99Var.getMeasuredHeight() : size <= 4 ? l99Var.getMeasuredHeight() / 2 : (int) (l99Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, d85 d85Var) {
        this.f = arrayList;
        this.h = d85Var;
    }

    public final void H(l99 l99Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                View childAt = l99Var.getChildAt(i);
                if (childAt instanceof oa5) {
                    oa5 oa5Var = (oa5) childAt;
                    if (oa5Var.getParticipant() != null) {
                        E(oa5Var, z);
                    }
                }
            }
        }
    }

    public final void I(l99 l99Var, boolean z) {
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
            zz7.a(new jk3(this, arrayList2, (byte) 2), true).c(this);
            gl.W3(l99Var);
        }
    }

    @Override // r99
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        int i2;
        oa5 oa5Var = (oa5) na9Var.a;
        ed2 participant = oa5Var.getParticipant();
        ArrayList arrayList = this.e;
        ed2 ed2Var = (ed2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((ed2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            oa5Var.a = i2;
            oa5Var.b = this;
            if (oa5Var.getMeasuredHeight() != F()) {
                oa5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            oa5Var.d = ed2Var;
            if (participant == null && !participant.equals(ed2Var) && oa5Var.e && oa5Var.getRenderer() != null) {
                E(oa5Var, false);
                E(oa5Var, true);
                return;
            } else {
                if (oa5Var.getRenderer() == null) {
                    oa5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        oa5Var.a = i2;
        oa5Var.b = this;
        if (oa5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        oa5Var.d = ed2Var;
        if (participant == null) {
        }
        if (oa5Var.getRenderer() == null) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return new v89(new ba5(this, viewGroup.getContext()));
    }
}
