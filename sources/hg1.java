// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hg1 extends bc9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ kg1 n;

    public hg1(kg1 kg1Var, Context context) {
        this.n = kg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        kg1 kg1Var = this.n;
        ArrayList arrayList = kg1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (kg1Var.s0) {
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

    @Override // bc9
    public final int b() {
        return this.d;
    }

    @Override // bc9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((a87) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // bc9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((a87) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // bc9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // bc9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // bc9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // bc9
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // bc9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // bc9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        yc2 yc2Var;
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
        View view = yc9Var.a;
        kg1 kg1Var = this.n;
        ArrayList arrayList = kg1Var.q0;
        if (i == this.e) {
            ((dc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        a87 a87Var = (a87) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof yc2)) {
            if (view instanceof rl1) {
                rl1 rl1Var = (rl1) view;
                rl1Var.setMessageObject(a87Var);
                rl1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        yc2 yc2Var2 = (yc2) view;
        yc2Var2.f6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(a87Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == yc9Var.f) {
            a87 a87Var2 = (a87) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = a87Var2.O3() == a87Var.O3() && a87Var2.Z0() == a87Var.Z0() && Math.abs(a87Var2.k.date - a87Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = a87Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) kg1Var).currentAccount;
                    j3 = a87.b2(i5, a87Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = a87Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) kg1Var).currentAccount;
                    yc2Var = yc2Var2;
                    j4 = a87.b2(i4, a87Var2.k, true, false);
                } else {
                    yc2Var = yc2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                yc2Var = yc2Var2;
            }
            if (d2 != yc9Var.f) {
                a87 a87Var3 = (a87) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(a87Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && a87Var3.O3() == a87Var.O3() && a87Var3.Z0() == a87Var.Z0() && Math.abs(a87Var3.k.date - a87Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = a87Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) kg1Var).currentAccount;
                        z3 = true;
                        j = a87.b2(i3, a87Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = a87Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) kg1Var).currentAccount;
                        j2 = a87.b2(i2, a87Var3.k, z3, false);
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
            yc2 yc2Var3 = yc2Var;
            yc2Var3.z3(a87Var, null, z, z2, false, false);
            yc2Var3.setHighlighted(false);
            yc2Var3.v3(kg1Var.x0);
        }
        yc2Var = yc2Var2;
        z = false;
        if (d2 != yc9Var.f) {
        }
        yc2 yc2Var32 = yc2Var;
        yc2Var32.z3(a87Var, null, z, z2, false, false);
        yc2Var32.setHighlighted(false);
        yc2Var32.v3(kg1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [gd2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [rl1] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        kg1 kg1Var = this.n;
        ArrayList arrayList = kg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) kg1Var).currentAccount;
                viewGroup3 = new yc2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            yc2 yc2Var = (yc2) viewGroup3;
            yc2Var.setDelegate(new cg1(this));
            yc2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? dg1Var = new dg1(context);
            dg1Var.setDelegate(new fg1(this));
            viewGroup2 = dg1Var;
        } else if (i == 2) {
            viewGroup2 = new eg2(context, null);
        } else if (i == 10) {
            ysbVar = ((e) kg1Var).resourceProvider;
            ?? gd2Var = new gd2(context, ysbVar);
            gd2Var.setDelegate(new red(this));
            viewGroup2 = gd2Var;
        } else {
            viewGroup2 = new dc2(context, null);
        }
        return sw6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        View view = yc9Var.a;
        byte b = 0;
        if ((view instanceof yc2) || (view instanceof rl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new gg1(this, view, yc9Var, b));
        }
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getMessageObject();
            yc2Var.setBackgroundDrawable(null);
            yc2Var.n3(true, false);
            yc2Var.setHighlighted(false);
        }
    }
}
