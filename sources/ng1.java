// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ng1 extends d89 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ pg1 n;

    public ng1(pg1 pg1Var, Context context) {
        this.n = pg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        pg1 pg1Var = this.n;
        ArrayList arrayList = pg1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (pg1Var.v0) {
            this.e = -1;
        } else {
            int i = this.d;
            this.d = i + 1;
            this.e = i;
        }
        int i2 = this.d;
        this.f = i2;
        int size = arrayList.size() + i2;
        this.d = size;
        this.h = size;
    }

    @Override // d89
    public final int b() {
        return this.d;
    }

    @Override // d89
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((n57) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // d89
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            s92 s92Var = s92.a;
            return 4;
        }
        return s92.c((n57) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // d89
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        nb2 nb2Var;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        long j4;
        int i4;
        int i5;
        View view = z89Var.a;
        pg1 pg1Var = this.n;
        ArrayList arrayList = pg1Var.t0;
        if (i == this.e) {
            ((qa2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        n57 n57Var = (n57) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof nb2)) {
            if (view instanceof pl1) {
                pl1 pl1Var = (pl1) view;
                pl1Var.setMessageObject(n57Var);
                pl1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        nb2 nb2Var2 = (nb2) view;
        nb2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(n57Var.k.reply_markup instanceof sqc) && d == z89Var.f) {
            n57 n57Var2 = (n57) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = n57Var2.c4() == n57Var.c4() && n57Var2.d1() == n57Var.d1() && Math.abs(n57Var2.k.date - n57Var.k.date) <= 300;
            if (z) {
                xvb xvbVar = n57Var.j1;
                if (xvbVar == null) {
                    i5 = ((e) pg1Var).currentAccount;
                    j3 = n57.j2(i5, n57Var.k, true, false);
                } else {
                    j3 = xvbVar.id;
                }
                xvb xvbVar2 = n57Var2.j1;
                if (xvbVar2 == null) {
                    i4 = ((e) pg1Var).currentAccount;
                    nb2Var = nb2Var2;
                    j4 = n57.j2(i4, n57Var2.k, true, false);
                } else {
                    nb2Var = nb2Var2;
                    j4 = xvbVar2.id;
                }
            } else {
                nb2Var = nb2Var2;
            }
            if (d2 != z89Var.f) {
                n57 n57Var3 = (n57) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(n57Var3.k.reply_markup instanceof sqc) && n57Var3.c4() == n57Var.c4() && n57Var3.d1() == n57Var.d1() && Math.abs(n57Var3.k.date - n57Var.k.date) <= 300;
                if (z4) {
                    xvb xvbVar3 = n57Var.j1;
                    if (xvbVar3 == null) {
                        i3 = ((e) pg1Var).currentAccount;
                        z3 = true;
                        j = n57.j2(i3, n57Var.k, true, false);
                    } else {
                        z3 = true;
                        j = xvbVar3.id;
                    }
                    xvb xvbVar4 = n57Var3.j1;
                    if (xvbVar4 == null) {
                        i2 = ((e) pg1Var).currentAccount;
                        j2 = n57.j2(i2, n57Var3.k, z3, false);
                    } else {
                        j2 = xvbVar4.id;
                    }
                    if (j != j2) {
                        z4 = false;
                    }
                }
                z2 = z4;
            } else {
                z2 = false;
            }
            nb2 nb2Var3 = nb2Var;
            nb2Var3.O3(n57Var, null, z, z2, false);
            nb2Var3.setHighlighted(false);
            nb2Var3.K3(pg1Var.A0);
        }
        nb2Var = nb2Var2;
        z = false;
        if (d2 != z89Var.f) {
        }
        nb2 nb2Var32 = nb2Var;
        nb2Var32.O3(n57Var, null, z, z2, false);
        nb2Var32.setHighlighted(false);
        nb2Var32.K3(pg1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [pl1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ub2] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ave aveVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup nb2Var;
        pg1 pg1Var = this.n;
        ArrayList arrayList = pg1Var.h;
        s92 s92Var = s92.P[i];
        s92 s92Var2 = s92.a;
        Context context = this.c;
        if (s92Var == s92Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) pg1Var).currentAccount;
                nb2Var = new nb2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                nb2Var = r6;
            }
            nb2 nb2Var2 = (nb2) nb2Var;
            nb2Var2.setDelegate(new jg1(this));
            nb2Var2.setAllowAssistant(true);
            viewGroup2 = nb2Var;
        } else if (s92Var.b()) {
            ?? y = pl1.y(context, s92Var, false, null);
            y.setAlwaysVisibleToUser(true);
            y.setDelegate(new lg1(this));
            viewGroup2 = y;
        } else if (s92Var == s92.c) {
            viewGroup2 = new ne2(context, null);
        } else if (s92Var == s92.s) {
            aveVar = ((e) pg1Var).resourceProvider;
            ?? ub2Var = new ub2(context, aveVar);
            ub2Var.setDelegate(new mm9((Object) this, (byte) 18));
            viewGroup2 = ub2Var;
        } else {
            viewGroup2 = new qa2(context, null);
        }
        return tm6.k(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        View view = z89Var.a;
        byte b = 0;
        if ((view instanceof nb2) || (view instanceof pl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new mg1(this, view, z89Var, b));
        }
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            nb2Var.getMessageObject();
            nb2Var.setBackgroundDrawable(null);
            nb2Var.C3(true, false);
            nb2Var.setHighlighted(false);
        }
    }
}
