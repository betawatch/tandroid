// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ch1 extends df9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ fh1 n;

    public ch1(fh1 fh1Var, Context context) {
        this.n = fh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (fh1Var.s0) {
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

    @Override // df9
    public final int b() {
        return this.d;
    }

    @Override // df9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((ca7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // df9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((ca7) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // df9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        td2 td2Var;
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
        View view = zf9Var.a;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.q0;
        if (i == this.e) {
            ((yc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        ca7 ca7Var = (ca7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof td2)) {
            if (view instanceof mm1) {
                mm1 mm1Var = (mm1) view;
                mm1Var.setMessageObject(ca7Var);
                mm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        td2 td2Var2 = (td2) view;
        td2Var2.h6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(ca7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == zf9Var.f) {
            ca7 ca7Var2 = (ca7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = ca7Var2.P3() == ca7Var.P3() && ca7Var2.a1() == ca7Var.a1() && Math.abs(ca7Var2.k.date - ca7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = ca7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) fh1Var).currentAccount;
                    j3 = ca7.c2(i5, ca7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = ca7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) fh1Var).currentAccount;
                    td2Var = td2Var2;
                    j4 = ca7.c2(i4, ca7Var2.k, true, false);
                } else {
                    td2Var = td2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                td2Var = td2Var2;
            }
            if (d2 != zf9Var.f) {
                ca7 ca7Var3 = (ca7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(ca7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && ca7Var3.P3() == ca7Var.P3() && ca7Var3.a1() == ca7Var.a1() && Math.abs(ca7Var3.k.date - ca7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = ca7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) fh1Var).currentAccount;
                        z3 = true;
                        j = ca7.c2(i3, ca7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = ca7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) fh1Var).currentAccount;
                        j2 = ca7.c2(i2, ca7Var3.k, z3, false);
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
            td2 td2Var3 = td2Var;
            td2Var3.A3(ca7Var, null, z, z2, false, false);
            td2Var3.setHighlighted(false);
            td2Var3.w3(fh1Var.x0);
        }
        td2Var = td2Var2;
        z = false;
        if (d2 != zf9Var.f) {
        }
        td2 td2Var32 = td2Var;
        td2Var32.A3(ca7Var, null, z, z2, false, false);
        td2Var32.setHighlighted(false);
        td2Var32.w3(fh1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [be2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [mm1] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) fh1Var).currentAccount;
                viewGroup3 = new td2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            td2 td2Var = (td2) viewGroup3;
            td2Var.setDelegate(new xg1(this));
            td2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? yg1Var = new yg1(context);
            yg1Var.setDelegate(new ah1(this));
            viewGroup2 = yg1Var;
        } else if (i == 2) {
            viewGroup2 = new zg2(context, null);
        } else if (i == 10) {
            ewbVar = ((e) fh1Var).resourceProvider;
            ?? be2Var = new be2(context, ewbVar);
            be2Var.setDelegate(new xhd(this));
            viewGroup2 = be2Var;
        } else {
            viewGroup2 = new yc2(context, null);
        }
        return xz6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        byte b = 0;
        if ((view instanceof td2) || (view instanceof mm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new bh1(this, view, zf9Var, b));
        }
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.getMessageObject();
            td2Var.setBackgroundDrawable(null);
            td2Var.o3(true, false);
            td2Var.setHighlighted(false);
        }
    }
}
