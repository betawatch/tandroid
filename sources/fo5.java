// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fo5 extends to9 {
    public fh2 c;
    public final int d;
    public ArrayList f;
    public tj5 h;
    public final yl5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fo5(fh2 fh2Var, int i, yl5 yl5Var) {
        this.c = fh2Var;
        this.d = i;
        this.n = yl5Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E(fm5 fm5Var, boolean z) {
        if (z) {
            if (fm5Var.getRenderer() == null) {
                fm5Var.setRenderer(ym5.c(this.f, this.h, null, null, fm5Var, fm5Var.getParticipant(), this.c, this.n));
            }
        } else if (fm5Var.getRenderer() != null) {
            fm5Var.getRenderer().setTabletGridView(null);
            fm5Var.setRenderer(null);
        }
    }

    public final int F() {
        uo9 uo9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? uo9Var.getMeasuredHeight() : size <= 4 ? uo9Var.getMeasuredHeight() / 2 : (int) (uo9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, tj5 tj5Var) {
        this.f = arrayList;
        this.h = tj5Var;
    }

    public final void H(uo9 uo9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                View childAt = uo9Var.getChildAt(i);
                if (childAt instanceof fm5) {
                    fm5 fm5Var = (fm5) childAt;
                    if (fm5Var.getParticipant() != null) {
                        E(fm5Var, z);
                    }
                }
            }
        }
    }

    public final void I(uo9 uo9Var, boolean z) {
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
            v28.a(new z82(this, arrayList2, (byte) 4), true).c(this);
            cn.Z3(uo9Var);
        }
    }

    @Override // zo9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        int i2;
        fm5 fm5Var = (fm5) vp9Var.a;
        gh2 participant = fm5Var.getParticipant();
        ArrayList arrayList = this.e;
        gh2 gh2Var = (gh2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((gh2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            fm5Var.a = i2;
            fm5Var.b = this;
            if (fm5Var.getMeasuredHeight() != F()) {
                fm5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            fm5Var.d = gh2Var;
            if (participant == null && !participant.equals(gh2Var) && fm5Var.e && fm5Var.getRenderer() != null) {
                E(fm5Var, false);
                E(fm5Var, true);
                return;
            } else {
                if (fm5Var.getRenderer() == null) {
                    fm5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        fm5Var.a = i2;
        fm5Var.b = this;
        if (fm5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        fm5Var.d = gh2Var;
        if (participant == null) {
        }
        if (fm5Var.getRenderer() == null) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new sl5(this, viewGroup.getContext()));
    }
}
