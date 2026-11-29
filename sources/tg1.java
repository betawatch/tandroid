// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tg1 extends aa9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ wg1 n;

    public tg1(wg1 wg1Var, Context context) {
        this.n = wg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        wg1 wg1Var = this.n;
        ArrayList arrayList = wg1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (wg1Var.s0) {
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

    @Override // aa9
    public final int b() {
        return this.d;
    }

    @Override // aa9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((s67) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // aa9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((s67) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // aa9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        bd2 bd2Var;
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
        View view = xa9Var.a;
        wg1 wg1Var = this.n;
        ArrayList arrayList = wg1Var.q0;
        if (i == this.e) {
            ((gc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        s67 s67Var = (s67) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof bd2)) {
            if (view instanceof dm1) {
                dm1 dm1Var = (dm1) view;
                dm1Var.setMessageObject(s67Var);
                dm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        bd2 bd2Var2 = (bd2) view;
        bd2Var2.f6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(s67Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == xa9Var.f) {
            s67 s67Var2 = (s67) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = s67Var2.O3() == s67Var.O3() && s67Var2.Z0() == s67Var.Z0() && Math.abs(s67Var2.k.date - s67Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = s67Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) wg1Var).currentAccount;
                    j3 = s67.b2(i5, s67Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = s67Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) wg1Var).currentAccount;
                    bd2Var = bd2Var2;
                    j4 = s67.b2(i4, s67Var2.k, true, false);
                } else {
                    bd2Var = bd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                bd2Var = bd2Var2;
            }
            if (d2 != xa9Var.f) {
                s67 s67Var3 = (s67) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(s67Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && s67Var3.O3() == s67Var.O3() && s67Var3.Z0() == s67Var.Z0() && Math.abs(s67Var3.k.date - s67Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = s67Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) wg1Var).currentAccount;
                        z3 = true;
                        j = s67.b2(i3, s67Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = s67Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) wg1Var).currentAccount;
                        j2 = s67.b2(i2, s67Var3.k, z3, false);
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
            bd2 bd2Var3 = bd2Var;
            bd2Var3.z3(s67Var, null, z, z2, false, false);
            bd2Var3.setHighlighted(false);
            bd2Var3.v3(wg1Var.x0);
        }
        bd2Var = bd2Var2;
        z = false;
        if (d2 != xa9Var.f) {
        }
        bd2 bd2Var32 = bd2Var;
        bd2Var32.z3(s67Var, null, z, z2, false, false);
        bd2Var32.setHighlighted(false);
        bd2Var32.v3(wg1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [jd2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [dm1] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        wg1 wg1Var = this.n;
        ArrayList arrayList = wg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) wg1Var).currentAccount;
                viewGroup3 = new bd2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            bd2 bd2Var = (bd2) viewGroup3;
            bd2Var.setDelegate(new og1(this));
            bd2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? pg1Var = new pg1(context);
            pg1Var.setDelegate(new rg1(this));
            viewGroup2 = pg1Var;
        } else if (i == 2) {
            viewGroup2 = new hg2(context, null);
        } else if (i == 10) {
            wqbVar = ((e) wg1Var).resourceProvider;
            ?? jd2Var = new jd2(context, wqbVar);
            jd2Var.setDelegate(new jcd((Object) this, (byte) 17));
            viewGroup2 = jd2Var;
        } else {
            viewGroup2 = new gc2(context, null);
        }
        return ow6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if ((view instanceof bd2) || (view instanceof dm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new sg1(this, view, xa9Var));
        }
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.getMessageObject();
            bd2Var.setBackgroundDrawable(null);
            bd2Var.n3(true, false);
            bd2Var.setHighlighted(false);
        }
    }
}
