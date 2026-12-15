// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class di5 extends dg9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public rd5 h;
    public final vf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public di5(ze2 ze2Var, int i, vf5 vf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = vf5Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    public final void E(cg5 cg5Var, boolean z) {
        if (z) {
            if (cg5Var.getRenderer() == null) {
                cg5Var.setRenderer(wg5.c(this.f, this.h, null, null, cg5Var, cg5Var.getParticipant(), this.c, this.n));
            }
        } else if (cg5Var.getRenderer() != null) {
            cg5Var.getRenderer().setTabletGridView(null);
            cg5Var.setRenderer(null);
        }
    }

    public final int F() {
        eg9 eg9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? eg9Var.getMeasuredHeight() : size <= 4 ? eg9Var.getMeasuredHeight() / 2 : (int) (eg9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, rd5 rd5Var) {
        this.f = arrayList;
        this.h = rd5Var;
    }

    public final void H(eg9 eg9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < eg9Var.getChildCount(); i++) {
                View childAt = eg9Var.getChildAt(i);
                if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (cg5Var.getParticipant() != null) {
                        E(cg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(eg9 eg9Var, boolean z) {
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
            r68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(eg9Var);
        }
    }

    @Override // jg9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        int i2;
        cg5 cg5Var = (cg5) fh9Var.a;
        af2 participant = cg5Var.getParticipant();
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
            cg5Var.a = i2;
            cg5Var.b = this;
            if (cg5Var.getMeasuredHeight() != F()) {
                cg5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            cg5Var.d = af2Var;
            if (participant == null && !participant.equals(af2Var) && cg5Var.e && cg5Var.getRenderer() != null) {
                E(cg5Var, false);
                E(cg5Var, true);
                return;
            } else {
                if (cg5Var.getRenderer() == null) {
                    cg5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        cg5Var.a = i2;
        cg5Var.b = this;
        if (cg5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        cg5Var.d = af2Var;
        if (participant == null) {
        }
        if (cg5Var.getRenderer() == null) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new pf5(this, viewGroup.getContext()));
    }
}
