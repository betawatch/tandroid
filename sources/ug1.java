// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ug1 extends rc9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ xg1 n;

    public ug1(xg1 xg1Var, Context context) {
        this.n = xg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        xg1 xg1Var = this.n;
        ArrayList arrayList = xg1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (xg1Var.s0) {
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

    @Override // rc9
    public final int b() {
        return this.d;
    }

    @Override // rc9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((s87) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // rc9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((s87) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // rc9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // rc9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        ld2 ld2Var;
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
        View view = od9Var.a;
        xg1 xg1Var = this.n;
        ArrayList arrayList = xg1Var.q0;
        if (i == this.e) {
            ((qc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        s87 s87Var = (s87) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof ld2)) {
            if (view instanceof em1) {
                em1 em1Var = (em1) view;
                em1Var.setMessageObject(s87Var);
                em1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        ld2 ld2Var2 = (ld2) view;
        ld2Var2.i6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(s87Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == od9Var.f) {
            s87 s87Var2 = (s87) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = s87Var2.O3() == s87Var.O3() && s87Var2.Z0() == s87Var.Z0() && Math.abs(s87Var2.k.date - s87Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = s87Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) xg1Var).currentAccount;
                    j3 = s87.b2(i5, s87Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = s87Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) xg1Var).currentAccount;
                    ld2Var = ld2Var2;
                    j4 = s87.b2(i4, s87Var2.k, true, false);
                } else {
                    ld2Var = ld2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                ld2Var = ld2Var2;
            }
            if (d2 != od9Var.f) {
                s87 s87Var3 = (s87) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(s87Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && s87Var3.O3() == s87Var.O3() && s87Var3.Z0() == s87Var.Z0() && Math.abs(s87Var3.k.date - s87Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = s87Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) xg1Var).currentAccount;
                        z3 = true;
                        j = s87.b2(i3, s87Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = s87Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) xg1Var).currentAccount;
                        j2 = s87.b2(i2, s87Var3.k, z3, false);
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
            ld2 ld2Var3 = ld2Var;
            ld2Var3.z3(s87Var, null, z, z2, false, false);
            ld2Var3.setHighlighted(false);
            ld2Var3.v3(xg1Var.x0);
        }
        ld2Var = ld2Var2;
        z = false;
        if (d2 != od9Var.f) {
        }
        ld2 ld2Var32 = ld2Var;
        ld2Var32.z3(s87Var, null, z, z2, false, false);
        ld2Var32.setHighlighted(false);
        ld2Var32.v3(xg1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [td2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [em1] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        xg1 xg1Var = this.n;
        ArrayList arrayList = xg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) xg1Var).currentAccount;
                viewGroup3 = new ld2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            ld2 ld2Var = (ld2) viewGroup3;
            ld2Var.setDelegate(new pg1(this));
            ld2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? qg1Var = new qg1(context);
            qg1Var.setDelegate(new sg1(this));
            viewGroup2 = qg1Var;
        } else if (i == 2) {
            viewGroup2 = new rg2(context, null);
        } else if (i == 10) {
            rtbVar = ((e) xg1Var).resourceProvider;
            ?? td2Var = new td2(context, rtbVar);
            td2Var.setDelegate(new rfd(this));
            viewGroup2 = td2Var;
        } else {
            viewGroup2 = new qc2(context, null);
        }
        return my6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        View view = od9Var.a;
        byte b = 0;
        if ((view instanceof ld2) || (view instanceof em1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new tg1(this, view, od9Var, b));
        }
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getMessageObject();
            ld2Var.setBackgroundDrawable(null);
            ld2Var.n3(true, false);
            ld2Var.setHighlighted(false);
        }
    }
}
