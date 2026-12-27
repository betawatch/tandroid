// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ri1 extends to9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ ui1 n;

    public ri1(ui1 ui1Var, Context context) {
        this.n = ui1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ui1 ui1Var = this.n;
        ArrayList arrayList = ui1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (ui1Var.v0) {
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

    @Override // to9
    public final int b() {
        return this.d;
    }

    @Override // to9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((vh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // to9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            xd2 xd2Var = xd2.a;
            return 4;
        }
        return xd2.c((vh7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // to9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        wf2 wf2Var;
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
        View view = pp9Var.a;
        ui1 ui1Var = this.n;
        ArrayList arrayList = ui1Var.t0;
        if (i == this.e) {
            ((ze2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        vh7 vh7Var = (vh7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof wf2)) {
            if (view instanceof zn1) {
                zn1 zn1Var = (zn1) view;
                zn1Var.setMessageObject(vh7Var);
                zn1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        wf2 wf2Var2 = (wf2) view;
        wf2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(vh7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == pp9Var.f) {
            vh7 vh7Var2 = (vh7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = vh7Var2.a4() == vh7Var.a4() && vh7Var2.d1() == vh7Var.d1() && Math.abs(vh7Var2.k.date - vh7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = vh7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) ui1Var).currentAccount;
                    j3 = vh7.i2(i5, vh7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = vh7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) ui1Var).currentAccount;
                    wf2Var = wf2Var2;
                    j4 = vh7.i2(i4, vh7Var2.k, true, false);
                } else {
                    wf2Var = wf2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                wf2Var = wf2Var2;
            }
            if (d2 != pp9Var.f) {
                vh7 vh7Var3 = (vh7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(vh7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && vh7Var3.a4() == vh7Var.a4() && vh7Var3.d1() == vh7Var.d1() && Math.abs(vh7Var3.k.date - vh7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = vh7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) ui1Var).currentAccount;
                        z3 = true;
                        j = vh7.i2(i3, vh7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = vh7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) ui1Var).currentAccount;
                        j2 = vh7.i2(i2, vh7Var3.k, z3, false);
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
            wf2 wf2Var3 = wf2Var;
            wf2Var3.M3(vh7Var, null, z, z2, false);
            wf2Var3.setHighlighted(false);
            wf2Var3.I3(ui1Var.A0);
        }
        wf2Var = wf2Var2;
        z = false;
        if (d2 != pp9Var.f) {
        }
        wf2 wf2Var32 = wf2Var;
        wf2Var32.M3(vh7Var, null, z, z2, false);
        wf2Var32.setHighlighted(false);
        wf2Var32.I3(ui1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [zn1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [eg2] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup wf2Var;
        ui1 ui1Var = this.n;
        ArrayList arrayList = ui1Var.h;
        xd2 xd2Var = xd2.P[i];
        xd2 xd2Var2 = xd2.a;
        Context context = this.c;
        if (xd2Var == xd2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ui1Var).currentAccount;
                wf2Var = new wf2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                wf2Var = r6;
            }
            wf2 wf2Var2 = (wf2) wf2Var;
            wf2Var2.setDelegate(new ni1(this));
            wf2Var2.setAllowAssistant(true);
            viewGroup2 = wf2Var;
        } else if (xd2Var.b()) {
            ?? x = zn1.x(context, xd2Var, false, null);
            x.setAlwaysVisibleToUser(true);
            x.setDelegate(new pi1(this));
            viewGroup2 = x;
        } else if (xd2Var == xd2.c) {
            viewGroup2 = new hj2(context, null);
        } else if (xd2Var == xd2.s) {
            krdVar = ((e) ui1Var).resourceProvider;
            ?? eg2Var = new eg2(context, krdVar);
            eg2Var.setDelegate(new mgf((Object) this, (byte) 16));
            viewGroup2 = eg2Var;
        } else {
            viewGroup2 = new ze2(context, null);
        }
        return qz6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        byte b = 0;
        if ((view instanceof wf2) || (view instanceof zn1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new qi1(this, view, pp9Var, b));
        }
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.getMessageObject();
            wf2Var.setBackgroundDrawable(null);
            wf2Var.A3(true, false);
            wf2Var.setHighlighted(false);
        }
    }
}
