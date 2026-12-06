// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ah1 extends ie9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ dh1 n;

    public ah1(dh1 dh1Var, Context context) {
        this.n = dh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        dh1 dh1Var = this.n;
        ArrayList arrayList = dh1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (dh1Var.s0) {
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

    @Override // ie9
    public final int b() {
        return this.d;
    }

    @Override // ie9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((k97) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((k97) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // ie9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        qd2 qd2Var;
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
        View view = ef9Var.a;
        dh1 dh1Var = this.n;
        ArrayList arrayList = dh1Var.q0;
        if (i == this.e) {
            ((vc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        k97 k97Var = (k97) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof qd2)) {
            if (view instanceof km1) {
                km1 km1Var = (km1) view;
                km1Var.setMessageObject(k97Var);
                km1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        qd2 qd2Var2 = (qd2) view;
        qd2Var2.h6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(k97Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == ef9Var.f) {
            k97 k97Var2 = (k97) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = k97Var2.P3() == k97Var.P3() && k97Var2.a1() == k97Var.a1() && Math.abs(k97Var2.k.date - k97Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = k97Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) dh1Var).currentAccount;
                    j3 = k97.c2(i5, k97Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = k97Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) dh1Var).currentAccount;
                    qd2Var = qd2Var2;
                    j4 = k97.c2(i4, k97Var2.k, true, false);
                } else {
                    qd2Var = qd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                qd2Var = qd2Var2;
            }
            if (d2 != ef9Var.f) {
                k97 k97Var3 = (k97) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(k97Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && k97Var3.P3() == k97Var.P3() && k97Var3.a1() == k97Var.a1() && Math.abs(k97Var3.k.date - k97Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = k97Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) dh1Var).currentAccount;
                        z3 = true;
                        j = k97.c2(i3, k97Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = k97Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) dh1Var).currentAccount;
                        j2 = k97.c2(i2, k97Var3.k, z3, false);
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
            qd2 qd2Var3 = qd2Var;
            qd2Var3.w3(k97Var, null, z, z2, false, false);
            qd2Var3.setHighlighted(false);
            qd2Var3.s3(dh1Var.x0);
        }
        qd2Var = qd2Var2;
        z = false;
        if (d2 != ef9Var.f) {
        }
        qd2 qd2Var32 = qd2Var;
        qd2Var32.w3(k97Var, null, z, z2, false, false);
        qd2Var32.setHighlighted(false);
        qd2Var32.s3(dh1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [yd2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [km1] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        dh1 dh1Var = this.n;
        ArrayList arrayList = dh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) dh1Var).currentAccount;
                viewGroup3 = new qd2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            qd2 qd2Var = (qd2) viewGroup3;
            qd2Var.setDelegate(new vg1(this));
            qd2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? wg1Var = new wg1(context);
            wg1Var.setDelegate(new yg1(this));
            viewGroup2 = wg1Var;
        } else if (i == 2) {
            viewGroup2 = new wg2(context, null);
        } else if (i == 10) {
            nvbVar = ((e) dh1Var).resourceProvider;
            ?? yd2Var = new yd2(context, nvbVar);
            yd2Var.setDelegate(new in6(this));
            viewGroup2 = yd2Var;
        } else {
            viewGroup2 = new vc2(context, null);
        }
        return ez6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        byte b = 0;
        if ((view instanceof qd2) || (view instanceof km1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new zg1(this, view, ef9Var, b));
        }
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.getMessageObject();
            qd2Var.setBackgroundDrawable(null);
            qd2Var.k3(true, false);
            qd2Var.setHighlighted(false);
        }
    }
}
