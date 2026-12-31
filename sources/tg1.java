// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tg1 extends vb9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ vg1 n;

    public tg1(vg1 vg1Var, Context context) {
        this.n = vg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        vg1 vg1Var = this.n;
        ArrayList arrayList = vg1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (vg1Var.v0) {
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

    @Override // vb9
    public final int b() {
        return this.d;
    }

    @Override // vb9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((z77) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // vb9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            na2 na2Var = na2.a;
            return 4;
        }
        return na2.c((z77) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // vb9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        hc2 hc2Var;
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
        View view = rc9Var.a;
        vg1 vg1Var = this.n;
        ArrayList arrayList = vg1Var.t0;
        if (i == this.e) {
            ((kb2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        z77 z77Var = (z77) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof hc2)) {
            if (view instanceof wl1) {
                wl1 wl1Var = (wl1) view;
                wl1Var.setMessageObject(z77Var);
                wl1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        hc2 hc2Var2 = (hc2) view;
        hc2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(z77Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == rc9Var.f) {
            z77 z77Var2 = (z77) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = z77Var2.c4() == z77Var.c4() && z77Var2.d1() == z77Var.d1() && Math.abs(z77Var2.k.date - z77Var.k.date) <= 300;
            if (z) {
                fyb fybVar = z77Var.j1;
                if (fybVar == null) {
                    i5 = ((e) vg1Var).currentAccount;
                    j3 = z77.j2(i5, z77Var.k, true, false);
                } else {
                    j3 = fybVar.id;
                }
                fyb fybVar2 = z77Var2.j1;
                if (fybVar2 == null) {
                    i4 = ((e) vg1Var).currentAccount;
                    hc2Var = hc2Var2;
                    j4 = z77.j2(i4, z77Var2.k, true, false);
                } else {
                    hc2Var = hc2Var2;
                    j4 = fybVar2.id;
                }
            } else {
                hc2Var = hc2Var2;
            }
            if (d2 != rc9Var.f) {
                z77 z77Var3 = (z77) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(z77Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && z77Var3.c4() == z77Var.c4() && z77Var3.d1() == z77Var.d1() && Math.abs(z77Var3.k.date - z77Var.k.date) <= 300;
                if (z4) {
                    fyb fybVar3 = z77Var.j1;
                    if (fybVar3 == null) {
                        i3 = ((e) vg1Var).currentAccount;
                        z3 = true;
                        j = z77.j2(i3, z77Var.k, true, false);
                    } else {
                        z3 = true;
                        j = fybVar3.id;
                    }
                    fyb fybVar4 = z77Var3.j1;
                    if (fybVar4 == null) {
                        i2 = ((e) vg1Var).currentAccount;
                        j2 = z77.j2(i2, z77Var3.k, z3, false);
                    } else {
                        j2 = fybVar4.id;
                    }
                    if (j != j2) {
                        z4 = false;
                    }
                }
                z2 = z4;
            } else {
                z2 = false;
            }
            hc2 hc2Var3 = hc2Var;
            hc2Var3.O3(z77Var, null, z, z2, false);
            hc2Var3.setHighlighted(false);
            hc2Var3.K3(vg1Var.A0);
        }
        hc2Var = hc2Var2;
        z = false;
        if (d2 != rc9Var.f) {
        }
        hc2 hc2Var32 = hc2Var;
        hc2Var32.O3(z77Var, null, z, z2, false);
        hc2Var32.setHighlighted(false);
        hc2Var32.K3(vg1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [wl1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [oc2] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup hc2Var;
        vg1 vg1Var = this.n;
        ArrayList arrayList = vg1Var.h;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        Context context = this.c;
        if (na2Var == na2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) vg1Var).currentAccount;
                hc2Var = new hc2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                hc2Var = r6;
            }
            hc2 hc2Var2 = (hc2) hc2Var;
            hc2Var2.setDelegate(new pg1(this));
            hc2Var2.setAllowAssistant(true);
            viewGroup2 = hc2Var;
        } else if (na2Var.b()) {
            ?? y = wl1.y(context, na2Var, false, null);
            y.setAlwaysVisibleToUser(true);
            y.setDelegate(new rg1(this));
            viewGroup2 = y;
        } else if (na2Var == na2.c) {
            viewGroup2 = new if2(context, null);
        } else if (na2Var == na2.s) {
            wueVar = ((e) vg1Var).resourceProvider;
            ?? oc2Var = new oc2(context, wueVar);
            oc2Var.setDelegate(new dig(this));
            viewGroup2 = oc2Var;
        } else {
            viewGroup2 = new kb2(context, null);
        }
        return zo6.j(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        byte b = 0;
        if ((view instanceof hc2) || (view instanceof wl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new sg1(this, view, rc9Var, b));
        }
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.getMessageObject();
            hc2Var.setBackgroundDrawable(null);
            hc2Var.C3(true, false);
            hc2Var.setHighlighted(false);
        }
    }
}
