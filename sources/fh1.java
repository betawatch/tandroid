// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fh1 extends fg9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ ih1 n;

    public fh1(ih1 ih1Var, Context context) {
        this.n = ih1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ih1 ih1Var = this.n;
        ArrayList arrayList = ih1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (ih1Var.s0) {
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

    @Override // fg9
    public final int b() {
        return this.d;
    }

    @Override // fg9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((xa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // fg9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            bc2 bc2Var = bc2.a;
            return 4;
        }
        return bc2.c((xa7) this.n.q0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // fg9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // fg9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // fg9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // fg9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // fg9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // fg9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        yd2 yd2Var;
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
        View view = bh9Var.a;
        ih1 ih1Var = this.n;
        ArrayList arrayList = ih1Var.q0;
        if (i == this.e) {
            ((dd2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        xa7 xa7Var = (xa7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof yd2)) {
            if (view instanceof lm1) {
                lm1 lm1Var = (lm1) view;
                lm1Var.setMessageObject(xa7Var);
                lm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        yd2 yd2Var2 = (yd2) view;
        yd2Var2.i6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(xa7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == bh9Var.f) {
            xa7 xa7Var2 = (xa7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = xa7Var2.Q3() == xa7Var.Q3() && xa7Var2.a1() == xa7Var.a1() && Math.abs(xa7Var2.k.date - xa7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = xa7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) ih1Var).currentAccount;
                    j3 = xa7.c2(i5, xa7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = xa7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) ih1Var).currentAccount;
                    yd2Var = yd2Var2;
                    j4 = xa7.c2(i4, xa7Var2.k, true, false);
                } else {
                    yd2Var = yd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                yd2Var = yd2Var2;
            }
            if (d2 != bh9Var.f) {
                xa7 xa7Var3 = (xa7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(xa7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && xa7Var3.Q3() == xa7Var.Q3() && xa7Var3.a1() == xa7Var.a1() && Math.abs(xa7Var3.k.date - xa7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = xa7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) ih1Var).currentAccount;
                        z3 = true;
                        j = xa7.c2(i3, xa7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = xa7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) ih1Var).currentAccount;
                        j2 = xa7.c2(i2, xa7Var3.k, z3, false);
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
            yd2 yd2Var3 = yd2Var;
            yd2Var3.A3(xa7Var, null, z, z2, false, false);
            yd2Var3.setHighlighted(false);
            yd2Var3.w3(ih1Var.x0);
        }
        yd2Var = yd2Var2;
        z = false;
        if (d2 != bh9Var.f) {
        }
        yd2 yd2Var32 = yd2Var;
        yd2Var32.A3(xa7Var, null, z, z2, false, false);
        yd2Var32.setHighlighted(false);
        yd2Var32.w3(ih1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [lm1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ge2] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        rxb rxbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup yd2Var;
        ih1 ih1Var = this.n;
        ArrayList arrayList = ih1Var.h;
        bc2 bc2Var = bc2.M[i];
        bc2 bc2Var2 = bc2.a;
        Context context = this.c;
        if (bc2Var == bc2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ih1Var).currentAccount;
                yd2Var = new yd2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                yd2Var = r6;
            }
            yd2 yd2Var2 = (yd2) yd2Var;
            yd2Var2.setDelegate(new bh1(this));
            yd2Var2.setAllowAssistant(true);
            viewGroup2 = yd2Var;
        } else if (bc2Var.b()) {
            ?? D = lm1.D(context, bc2Var, false, null);
            D.setAlwaysVisibleToUser(true);
            D.setDelegate(new dh1(this));
            viewGroup2 = D;
        } else if (bc2Var == bc2.c) {
            viewGroup2 = new jh2(context, null);
        } else if (bc2Var == bc2.s) {
            rxbVar = ((e) ih1Var).resourceProvider;
            ?? ge2Var = new ge2(context, rxbVar);
            ge2Var.setDelegate(new rjd(this));
            viewGroup2 = ge2Var;
        } else {
            viewGroup2 = new dd2(context, null);
        }
        return a37.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        byte b = 0;
        if ((view instanceof yd2) || (view instanceof lm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new eh1(this, view, bh9Var, b));
        }
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            yd2Var.setBackgroundDrawable(null);
            yd2Var.o3(true, false);
            yd2Var.setHighlighted(false);
        }
    }
}
