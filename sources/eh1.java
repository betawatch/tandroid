// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eh1 extends mf9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ hh1 n;

    public eh1(hh1 hh1Var, Context context) {
        this.n = hh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        hh1 hh1Var = this.n;
        ArrayList arrayList = hh1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (hh1Var.s0) {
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

    @Override // mf9
    public final int b() {
        return this.d;
    }

    @Override // mf9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((pa7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // mf9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((pa7) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // mf9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        vd2 vd2Var;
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
        View view = ig9Var.a;
        hh1 hh1Var = this.n;
        ArrayList arrayList = hh1Var.q0;
        if (i == this.e) {
            ((ad2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        pa7 pa7Var = (pa7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof vd2)) {
            if (view instanceof pm1) {
                pm1 pm1Var = (pm1) view;
                pm1Var.setMessageObject(pa7Var);
                pm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        vd2 vd2Var2 = (vd2) view;
        vd2Var2.h6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(pa7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == ig9Var.f) {
            pa7 pa7Var2 = (pa7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = pa7Var2.P3() == pa7Var.P3() && pa7Var2.a1() == pa7Var.a1() && Math.abs(pa7Var2.k.date - pa7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = pa7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) hh1Var).currentAccount;
                    j3 = pa7.c2(i5, pa7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = pa7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) hh1Var).currentAccount;
                    vd2Var = vd2Var2;
                    j4 = pa7.c2(i4, pa7Var2.k, true, false);
                } else {
                    vd2Var = vd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                vd2Var = vd2Var2;
            }
            if (d2 != ig9Var.f) {
                pa7 pa7Var3 = (pa7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(pa7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && pa7Var3.P3() == pa7Var.P3() && pa7Var3.a1() == pa7Var.a1() && Math.abs(pa7Var3.k.date - pa7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = pa7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) hh1Var).currentAccount;
                        z3 = true;
                        j = pa7.c2(i3, pa7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = pa7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) hh1Var).currentAccount;
                        j2 = pa7.c2(i2, pa7Var3.k, z3, false);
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
            vd2 vd2Var3 = vd2Var;
            vd2Var3.w3(pa7Var, null, z, z2, false, false);
            vd2Var3.setHighlighted(false);
            vd2Var3.s3(hh1Var.x0);
        }
        vd2Var = vd2Var2;
        z = false;
        if (d2 != ig9Var.f) {
        }
        vd2 vd2Var32 = vd2Var;
        vd2Var32.w3(pa7Var, null, z, z2, false, false);
        vd2Var32.setHighlighted(false);
        vd2Var32.s3(hh1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [de2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [pm1] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        hh1 hh1Var = this.n;
        ArrayList arrayList = hh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) hh1Var).currentAccount;
                viewGroup3 = new vd2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            vd2 vd2Var = (vd2) viewGroup3;
            vd2Var.setDelegate(new zg1(this));
            vd2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? ah1Var = new ah1(context);
            ah1Var.setDelegate(new ch1(this));
            viewGroup2 = ah1Var;
        } else if (i == 2) {
            viewGroup2 = new ah2(context, null);
        } else if (i == 10) {
            iwbVar = ((e) hh1Var).resourceProvider;
            ?? de2Var = new de2(context, iwbVar);
            de2Var.setDelegate(new oo6(this));
            viewGroup2 = de2Var;
        } else {
            viewGroup2 = new ad2(context, null);
        }
        return j07.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        byte b = 0;
        if ((view instanceof vd2) || (view instanceof pm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new dh1(this, view, ig9Var, b));
        }
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.getMessageObject();
            vd2Var.setBackgroundDrawable(null);
            vd2Var.k3(true, false);
            vd2Var.setHighlighted(false);
        }
    }
}
