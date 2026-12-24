// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ch1 extends gi9 {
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

    @Override // gi9
    public final int b() {
        return this.d;
    }

    @Override // gi9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((fc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // gi9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            ac2 ac2Var = ac2.a;
            return 4;
        }
        return ac2.c((fc7) this.n.q0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // gi9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        View view = cj9Var.a;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.q0;
        if (i == this.e) {
            ((cd2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        fc7 fc7Var = (fc7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof yd2)) {
            if (view instanceof im1) {
                im1 im1Var = (im1) view;
                im1Var.setMessageObject(fc7Var);
                im1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        yd2 yd2Var2 = (yd2) view;
        yd2Var2.i6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(fc7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == cj9Var.f) {
            fc7 fc7Var2 = (fc7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = fc7Var2.Y3() == fc7Var.Y3() && fc7Var2.d1() == fc7Var.d1() && Math.abs(fc7Var2.k.date - fc7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = fc7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) fh1Var).currentAccount;
                    j3 = fc7.f2(i5, fc7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = fc7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) fh1Var).currentAccount;
                    yd2Var = yd2Var2;
                    j4 = fc7.f2(i4, fc7Var2.k, true, false);
                } else {
                    yd2Var = yd2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                yd2Var = yd2Var2;
            }
            if (d2 != cj9Var.f) {
                fc7 fc7Var3 = (fc7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(fc7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && fc7Var3.Y3() == fc7Var.Y3() && fc7Var3.d1() == fc7Var.d1() && Math.abs(fc7Var3.k.date - fc7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = fc7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) fh1Var).currentAccount;
                        z3 = true;
                        j = fc7.f2(i3, fc7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = fc7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) fh1Var).currentAccount;
                        j2 = fc7.f2(i2, fc7Var3.k, z3, false);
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
            yd2Var3.K3(fc7Var, null, z, z2, false);
            yd2Var3.setHighlighted(false);
            yd2Var3.G3(fh1Var.x0);
        }
        yd2Var = yd2Var2;
        z = false;
        if (d2 != cj9Var.f) {
        }
        yd2 yd2Var32 = yd2Var;
        yd2Var32.K3(fc7Var, null, z, z2, false);
        yd2Var32.setHighlighted(false);
        yd2Var32.G3(fh1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [im1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ge2] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup yd2Var;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.h;
        ac2 ac2Var = ac2.M[i];
        ac2 ac2Var2 = ac2.a;
        Context context = this.c;
        if (ac2Var == ac2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) fh1Var).currentAccount;
                yd2Var = new yd2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                yd2Var = r6;
            }
            yd2 yd2Var2 = (yd2) yd2Var;
            yd2Var2.setDelegate(new yg1(this));
            yd2Var2.setAllowAssistant(true);
            viewGroup2 = yd2Var;
        } else if (ac2Var.b()) {
            ?? B = im1.B(context, ac2Var, false, null);
            B.setAlwaysVisibleToUser(true);
            B.setDelegate(new ah1(this));
            viewGroup2 = B;
        } else if (ac2Var == ac2.c) {
            viewGroup2 = new jh2(context, null);
        } else if (ac2Var == ac2.s) {
            k0cVar = ((e) fh1Var).resourceProvider;
            ?? ge2Var = new ge2(context, k0cVar);
            ge2Var.setDelegate(new mnd((Object) this, (byte) 16));
            viewGroup2 = ge2Var;
        } else {
            viewGroup2 = new cd2(context, null);
        }
        return j47.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        byte b = 0;
        if ((view instanceof yd2) || (view instanceof im1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new bh1(this, view, cj9Var, b));
        }
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            yd2Var.setBackgroundDrawable(null);
            yd2Var.y3(true, false);
            yd2Var.setHighlighted(false);
        }
    }
}
