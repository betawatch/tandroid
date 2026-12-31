// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class of5 extends qb9 {
    public ed2 c;
    public final int d;
    public ArrayList f;
    public dc5 h;
    public final rd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public of5(ed2 ed2Var, int i, rd5 rd5Var) {
        this.c = ed2Var;
        this.d = i;
        this.n = rd5Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void E(xd5 xd5Var, boolean z) {
        if (z) {
            if (xd5Var.getRenderer() == null) {
                xd5Var.setRenderer(qe5.c(this.f, this.h, null, null, xd5Var, xd5Var.getParticipant(), this.c, this.n));
            }
        } else if (xd5Var.getRenderer() != null) {
            xd5Var.getRenderer().setTabletGridView(null);
            xd5Var.setRenderer(null);
        }
    }

    public final int F() {
        rb9 rb9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? rb9Var.getMeasuredHeight() : size <= 4 ? rb9Var.getMeasuredHeight() / 2 : (int) (rb9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, dc5 dc5Var) {
        this.f = arrayList;
        this.h = dc5Var;
    }

    public final void H(rb9 rb9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                View childAt = rb9Var.getChildAt(i);
                if (childAt instanceof xd5) {
                    xd5 xd5Var = (xd5) childAt;
                    if (xd5Var.getParticipant() != null) {
                        E(xd5Var, z);
                    }
                }
            }
        }
    }

    public final void I(rb9 rb9Var, boolean z) {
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
            f48.a(new p52(this, arrayList2, (byte) 3), true).c(this);
            pm.a4(rb9Var);
        }
    }

    @Override // vb9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        int i2;
        xd5 xd5Var = (xd5) rc9Var.a;
        fd2 participant = xd5Var.getParticipant();
        ArrayList arrayList = this.e;
        fd2 fd2Var = (fd2) arrayList.get(i);
        xyb xybVar = ((fd2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            xd5Var.a = i2;
            xd5Var.b = this;
            if (xd5Var.getMeasuredHeight() != F()) {
                xd5Var.requestLayout();
            }
            l5.a(this.d);
            bnc bncVar = this.c.J;
            xd5Var.d = fd2Var;
            if (participant == null && !participant.equals(fd2Var) && xd5Var.e && xd5Var.getRenderer() != null) {
                E(xd5Var, false);
                E(xd5Var, true);
                return;
            } else {
                if (xd5Var.getRenderer() == null) {
                    xd5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        xd5Var.a = i2;
        xd5Var.b = this;
        if (xd5Var.getMeasuredHeight() != F()) {
        }
        l5.a(this.d);
        bnc bncVar2 = this.c.J;
        xd5Var.d = fd2Var;
        if (participant == null) {
        }
        if (xd5Var.getRenderer() == null) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new bb9(new ld5(this, viewGroup.getContext()));
    }
}
