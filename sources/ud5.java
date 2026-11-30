// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ud5 extends qa9 {
    public ed2 c;
    public final int d;
    public ArrayList f;
    public h95 h;
    public final lb5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ud5(ed2 ed2Var, int i, lb5 lb5Var) {
        this.c = ed2Var;
        this.d = i;
        this.n = lb5Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void E(sb5 sb5Var, boolean z) {
        if (z) {
            if (sb5Var.getRenderer() == null) {
                sb5Var.setRenderer(mc5.c(this.f, this.h, null, null, sb5Var, sb5Var.getParticipant(), this.c, this.n));
            }
        } else if (sb5Var.getRenderer() != null) {
            sb5Var.getRenderer().setTabletGridView(null);
            sb5Var.setRenderer(null);
        }
    }

    public final int F() {
        ra9 ra9Var = this.n.f4;
        int size = this.e.size();
        return size <= 1 ? ra9Var.getMeasuredHeight() : size <= 4 ? ra9Var.getMeasuredHeight() / 2 : (int) (ra9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, h95 h95Var) {
        this.f = arrayList;
        this.h = h95Var;
    }

    public final void H(ra9 ra9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                View childAt = ra9Var.getChildAt(i);
                if (childAt instanceof sb5) {
                    sb5 sb5Var = (sb5) childAt;
                    if (sb5Var.getParticipant() != null) {
                        E(sb5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ra9 ra9Var, boolean z) {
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
            g18.a(new p52(this, arrayList2, (byte) 3), true).c(this);
            hl.W3(ra9Var);
        }
    }

    @Override // xa9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        int i2;
        sb5 sb5Var = (sb5) ub9Var.a;
        fd2 participant = sb5Var.getParticipant();
        ArrayList arrayList = this.e;
        fd2 fd2Var = (fd2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((fd2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            sb5Var.a = i2;
            sb5Var.b = this;
            if (sb5Var.getMeasuredHeight() != F()) {
                sb5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            sb5Var.d = fd2Var;
            if (participant == null && !participant.equals(fd2Var) && sb5Var.e && sb5Var.getRenderer() != null) {
                E(sb5Var, false);
                E(sb5Var, true);
                return;
            } else {
                if (sb5Var.getRenderer() == null) {
                    sb5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        sb5Var.a = i2;
        sb5Var.b = this;
        if (sb5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        sb5Var.d = fd2Var;
        if (participant == null) {
        }
        if (sb5Var.getRenderer() == null) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ba9(new fb5(this, viewGroup.getContext()));
    }
}
