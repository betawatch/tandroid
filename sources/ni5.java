// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ni5 extends bh9 {
    public oe2 c;
    public final int d;
    public ArrayList f;
    public ye5 h;
    public final og5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ni5(oe2 oe2Var, int i, og5 og5Var) {
        this.c = oe2Var;
        this.d = i;
        this.n = og5Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void E(ug5 ug5Var, boolean z) {
        if (z) {
            if (ug5Var.getRenderer() == null) {
                ug5Var.setRenderer(nh5.c(this.f, this.h, null, null, ug5Var, ug5Var.getParticipant(), this.c, this.n));
            }
        } else if (ug5Var.getRenderer() != null) {
            ug5Var.getRenderer().setTabletGridView(null);
            ug5Var.setRenderer(null);
        }
    }

    public final int F() {
        ch9 ch9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? ch9Var.getMeasuredHeight() : size <= 4 ? ch9Var.getMeasuredHeight() / 2 : (int) (ch9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ye5 ye5Var) {
        this.f = arrayList;
        this.h = ye5Var;
    }

    public final void H(ch9 ch9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                View childAt = ch9Var.getChildAt(i);
                if (childAt instanceof ug5) {
                    ug5 ug5Var = (ug5) childAt;
                    if (ug5Var.getParticipant() != null) {
                        E(ug5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ch9 ch9Var, boolean z) {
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
            p88.a(new t62(this, arrayList2, (byte) 3), true).c(this);
            nm.a4(ch9Var);
        }
    }

    @Override // gh9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        ug5 ug5Var = (ug5) ci9Var.a;
        pe2 participant = ug5Var.getParticipant();
        ArrayList arrayList = this.e;
        pe2 pe2Var = (pe2) arrayList.get(i);
        u3c u3cVar = ((pe2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            ug5Var.a = i2;
            ug5Var.b = this;
            if (ug5Var.getMeasuredHeight() != F()) {
                ug5Var.requestLayout();
            }
            j5.a(this.d);
            ukc ukcVar = this.c.J;
            ug5Var.d = pe2Var;
            if (participant == null && !participant.equals(pe2Var) && ug5Var.e && ug5Var.getRenderer() != null) {
                E(ug5Var, false);
                E(ug5Var, true);
                return;
            } else {
                if (ug5Var.getRenderer() == null) {
                    ug5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ug5Var.a = i2;
        ug5Var.b = this;
        if (ug5Var.getMeasuredHeight() != F()) {
        }
        j5.a(this.d);
        ukc ukcVar2 = this.c.J;
        ug5Var.d = pe2Var;
        if (participant == null) {
        }
        if (ug5Var.getRenderer() == null) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new mg9(new ig5(this, viewGroup.getContext()));
    }
}
