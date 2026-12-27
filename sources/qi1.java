// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qi1 extends un9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ ti1 n;

    public qi1(ti1 ti1Var, Context context) {
        this.n = ti1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ti1 ti1Var = this.n;
        ArrayList arrayList = ti1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (ti1Var.v0) {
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

    @Override // un9
    public final int b() {
        return this.d;
    }

    @Override // un9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((hh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // un9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            wd2 wd2Var = wd2.a;
            return 4;
        }
        return wd2.c((hh7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // un9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        vf2 vf2Var;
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
        View view = qo9Var.a;
        ti1 ti1Var = this.n;
        ArrayList arrayList = ti1Var.t0;
        if (i == this.e) {
            ((ye2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        hh7 hh7Var = (hh7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof vf2)) {
            if (view instanceof yn1) {
                yn1 yn1Var = (yn1) view;
                yn1Var.setMessageObject(hh7Var);
                yn1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        vf2 vf2Var2 = (vf2) view;
        vf2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(hh7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == qo9Var.f) {
            hh7 hh7Var2 = (hh7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = hh7Var2.a4() == hh7Var.a4() && hh7Var2.d1() == hh7Var.d1() && Math.abs(hh7Var2.k.date - hh7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = hh7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) ti1Var).currentAccount;
                    j3 = hh7.i2(i5, hh7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = hh7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) ti1Var).currentAccount;
                    vf2Var = vf2Var2;
                    j4 = hh7.i2(i4, hh7Var2.k, true, false);
                } else {
                    vf2Var = vf2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                vf2Var = vf2Var2;
            }
            if (d2 != qo9Var.f) {
                hh7 hh7Var3 = (hh7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(hh7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && hh7Var3.a4() == hh7Var.a4() && hh7Var3.d1() == hh7Var.d1() && Math.abs(hh7Var3.k.date - hh7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = hh7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) ti1Var).currentAccount;
                        z3 = true;
                        j = hh7.i2(i3, hh7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = hh7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) ti1Var).currentAccount;
                        j2 = hh7.i2(i2, hh7Var3.k, z3, false);
                    } else {
                        j2 = tL_forumTopic4.id;
                    }
                    if (j != j2) {
                        z4 = false;
                    }
                }
                z2 = z4;
            } else {
                z2 = false;
            }
            vf2 vf2Var3 = vf2Var;
            vf2Var3.M3(hh7Var, null, z, z2, false);
            vf2Var3.setHighlighted(false);
            vf2Var3.I3(ti1Var.A0);
        }
        vf2Var = vf2Var2;
        z = false;
        if (d2 != qo9Var.f) {
        }
        vf2 vf2Var32 = vf2Var;
        vf2Var32.M3(hh7Var, null, z, z2, false);
        vf2Var32.setHighlighted(false);
        vf2Var32.I3(ti1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [yn1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [dg2] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup vf2Var;
        ti1 ti1Var = this.n;
        ArrayList arrayList = ti1Var.h;
        wd2 wd2Var = wd2.P[i];
        wd2 wd2Var2 = wd2.a;
        Context context = this.c;
        if (wd2Var == wd2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ti1Var).currentAccount;
                vf2Var = new vf2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                vf2Var = r6;
            }
            vf2 vf2Var2 = (vf2) vf2Var;
            vf2Var2.setDelegate(new mi1(this));
            vf2Var2.setAllowAssistant(true);
            viewGroup2 = vf2Var;
        } else if (wd2Var.b()) {
            ?? x = yn1.x(context, wd2Var, false, null);
            x.setAlwaysVisibleToUser(true);
            x.setDelegate(new oi1(this));
            viewGroup2 = x;
        } else if (wd2Var == wd2.c) {
            viewGroup2 = new gj2(context, null);
        } else if (wd2Var == wd2.s) {
            bqdVar = ((e) ti1Var).resourceProvider;
            ?? dg2Var = new dg2(context, bqdVar);
            dg2Var.setDelegate(new xef((Object) this, (byte) 16));
            viewGroup2 = dg2Var;
        } else {
            viewGroup2 = new ye2(context, null);
        }
        return cz6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        byte b = 0;
        if ((view instanceof vf2) || (view instanceof yn1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new pi1(this, view, qo9Var, b));
        }
        if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            vf2Var.getMessageObject();
            vf2Var.setBackgroundDrawable(null);
            vf2Var.A3(true, false);
            vf2Var.setHighlighted(false);
        }
    }
}
