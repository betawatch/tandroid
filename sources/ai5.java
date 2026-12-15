// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ai5 extends zf9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public od5 h;
    public final sf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ai5(ze2 ze2Var, int i, sf5 sf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = sf5Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public final void E(zf5 zf5Var, boolean z) {
        if (z) {
            if (zf5Var.getRenderer() == null) {
                zf5Var.setRenderer(tg5.c(this.f, this.h, null, null, zf5Var, zf5Var.getParticipant(), this.c, this.n));
            }
        } else if (zf5Var.getRenderer() != null) {
            zf5Var.getRenderer().setTabletGridView(null);
            zf5Var.setRenderer(null);
        }
    }

    public final int F() {
        ag9 ag9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? ag9Var.getMeasuredHeight() : size <= 4 ? ag9Var.getMeasuredHeight() / 2 : (int) (ag9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, od5 od5Var) {
        this.f = arrayList;
        this.h = od5Var;
    }

    public final void H(ag9 ag9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ag9Var.getChildCount(); i++) {
                View childAt = ag9Var.getChildAt(i);
                if (childAt instanceof zf5) {
                    zf5 zf5Var = (zf5) childAt;
                    if (zf5Var.getParticipant() != null) {
                        E(zf5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ag9 ag9Var, boolean z) {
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
            n68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(ag9Var);
        }
    }

    @Override // fg9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        int i2;
        zf5 zf5Var = (zf5) bh9Var.a;
        af2 participant = zf5Var.getParticipant();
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
            zf5Var.a = i2;
            zf5Var.b = this;
            if (zf5Var.getMeasuredHeight() != F()) {
                zf5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            zf5Var.d = af2Var;
            if (participant == null && !participant.equals(af2Var) && zf5Var.e && zf5Var.getRenderer() != null) {
                E(zf5Var, false);
                E(zf5Var, true);
                return;
            } else {
                if (zf5Var.getRenderer() == null) {
                    zf5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        zf5Var.a = i2;
        zf5Var.b = this;
        if (zf5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        zf5Var.d = af2Var;
        if (participant == null) {
        }
        if (zf5Var.getRenderer() == null) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new kf9(new mf5(this, viewGroup.getContext()));
    }
}
