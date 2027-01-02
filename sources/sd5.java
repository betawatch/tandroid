// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sd5 extends z79 {
    public jc2 c;
    public final int d;
    public ArrayList f;
    public ha5 h;
    public final vb5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public sd5(jc2 jc2Var, int i, vb5 vb5Var) {
        this.c = jc2Var;
        this.d = i;
        this.n = vb5Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final void E(bc5 bc5Var, boolean z) {
        if (z) {
            if (bc5Var.getRenderer() == null) {
                bc5Var.setRenderer(uc5.c(this.f, this.h, null, null, bc5Var, bc5Var.getParticipant(), this.c, this.n));
            }
        } else if (bc5Var.getRenderer() != null) {
            bc5Var.getRenderer().setTabletGridView(null);
            bc5Var.setRenderer(null);
        }
    }

    public final int F() {
        a89 a89Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? a89Var.getMeasuredHeight() : size <= 4 ? a89Var.getMeasuredHeight() / 2 : (int) (a89Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ha5 ha5Var) {
        this.f = arrayList;
        this.h = ha5Var;
    }

    public final void H(a89 a89Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < a89Var.getChildCount(); i++) {
                View childAt = a89Var.getChildAt(i);
                if (childAt instanceof bc5) {
                    bc5 bc5Var = (bc5) childAt;
                    if (bc5Var.getParticipant() != null) {
                        E(bc5Var, z);
                    }
                }
            }
        }
    }

    public final void I(a89 a89Var, boolean z) {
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
            vp7.a(new c52(this, arrayList2, (byte) 3), true).c(this);
            pm.a4(a89Var);
        }
    }

    @Override // d89
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        bc5 bc5Var = (bc5) z89Var.a;
        kc2 participant = bc5Var.getParticipant();
        ArrayList arrayList = this.e;
        kc2 kc2Var = (kc2) arrayList.get(i);
        pwb pwbVar = ((kc2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            bc5Var.a = i2;
            bc5Var.b = this;
            if (bc5Var.getMeasuredHeight() != F()) {
                bc5Var.requestLayout();
            }
            l5.a(this.d);
            ylc ylcVar = this.c.J;
            bc5Var.d = kc2Var;
            if (participant == null && !participant.equals(kc2Var) && bc5Var.e && bc5Var.getRenderer() != null) {
                E(bc5Var, false);
                E(bc5Var, true);
                return;
            } else {
                if (bc5Var.getRenderer() == null) {
                    bc5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        bc5Var.a = i2;
        bc5Var.b = this;
        if (bc5Var.getMeasuredHeight() != F()) {
        }
        l5.a(this.d);
        ylc ylcVar2 = this.c.J;
        bc5Var.d = kc2Var;
        if (participant == null) {
        }
        if (bc5Var.getRenderer() == null) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return new k79(new pb5(this, viewGroup.getContext()));
    }
}
