// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ih1 extends gh9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ kh1 n;

    public ih1(kh1 kh1Var, Context context) {
        this.n = kh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        kh1 kh1Var = this.n;
        ArrayList arrayList = kh1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (kh1Var.v0) {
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

    @Override // gh9
    public final int b() {
        return this.d;
    }

    @Override // gh9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((dc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // gh9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            vb2 vb2Var = vb2.a;
            return 4;
        }
        return vb2.c((dc7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // gh9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        pd2 pd2Var;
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
        View view = ci9Var.a;
        kh1 kh1Var = this.n;
        ArrayList arrayList = kh1Var.t0;
        if (i == this.e) {
            ((sc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        dc7 dc7Var = (dc7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof pd2)) {
            if (view instanceof pm1) {
                pm1 pm1Var = (pm1) view;
                pm1Var.setMessageObject(dc7Var);
                pm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        pd2 pd2Var2 = (pd2) view;
        pd2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(dc7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == ci9Var.f) {
            dc7 dc7Var2 = (dc7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = dc7Var2.c4() == dc7Var.c4() && dc7Var2.d1() == dc7Var.d1() && Math.abs(dc7Var2.k.date - dc7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = dc7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) kh1Var).currentAccount;
                    j3 = dc7.j2(i5, dc7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = dc7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) kh1Var).currentAccount;
                    pd2Var = pd2Var2;
                    j4 = dc7.j2(i4, dc7Var2.k, true, false);
                } else {
                    pd2Var = pd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                pd2Var = pd2Var2;
            }
            if (d2 != ci9Var.f) {
                dc7 dc7Var3 = (dc7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(dc7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && dc7Var3.c4() == dc7Var.c4() && dc7Var3.d1() == dc7Var.d1() && Math.abs(dc7Var3.k.date - dc7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = dc7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) kh1Var).currentAccount;
                        z3 = true;
                        j = dc7.j2(i3, dc7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = dc7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) kh1Var).currentAccount;
                        j2 = dc7.j2(i2, dc7Var3.k, z3, false);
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
            pd2 pd2Var3 = pd2Var;
            pd2Var3.O3(dc7Var, null, z, z2, false);
            pd2Var3.setHighlighted(false);
            pd2Var3.K3(kh1Var.A0);
        }
        pd2Var = pd2Var2;
        z = false;
        if (d2 != ci9Var.f) {
        }
        pd2 pd2Var32 = pd2Var;
        pd2Var32.O3(dc7Var, null, z, z2, false);
        pd2Var32.setHighlighted(false);
        pd2Var32.K3(kh1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [pm1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [xd2] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup pd2Var;
        kh1 kh1Var = this.n;
        ArrayList arrayList = kh1Var.h;
        vb2 vb2Var = vb2.P[i];
        vb2 vb2Var2 = vb2.a;
        Context context = this.c;
        if (vb2Var == vb2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) kh1Var).currentAccount;
                pd2Var = new pd2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                pd2Var = r6;
            }
            pd2 pd2Var2 = (pd2) pd2Var;
            pd2Var2.setDelegate(new eh1(this));
            pd2Var2.setAllowAssistant(true);
            viewGroup2 = pd2Var;
        } else if (vb2Var.b()) {
            ?? z = pm1.z(context, vb2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new gh1(this));
            viewGroup2 = z;
        } else if (vb2Var == vb2.c) {
            viewGroup2 = new vg2(context, null);
        } else if (vb2Var == vb2.s) {
            uleVar = ((e) kh1Var).resourceProvider;
            ?? xd2Var = new xd2(context, uleVar);
            xd2Var.setDelegate(new oag(this));
            viewGroup2 = xd2Var;
        } else {
            viewGroup2 = new sc2(context, null);
        }
        return zt6.i(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        byte b = 0;
        if ((view instanceof pd2) || (view instanceof pm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new hh1(this, view, ci9Var, b));
        }
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.getMessageObject();
            pd2Var.setBackgroundDrawable(null);
            pd2Var.C3(true, false);
            pd2Var.setHighlighted(false);
        }
    }
}
