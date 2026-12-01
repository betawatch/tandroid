// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class du1 extends frb {
    public ov1 w0;

    @Override // qrb
    public final void H(int i, int i2, a87 a87Var) {
        a aVar;
        a aVar2;
        v77 S6;
        ov1 ov1Var = this.w0;
        if (ov1Var != null) {
            int min = Math.min(i2, ov1Var.getMessagesController().l4.W1.f() + i);
            if (a87Var.c1() != 0 && (S6 = this.w0.S6(a87Var.c1())) != null && !S6.i) {
                a87Var = S6.h;
            }
            if (a87Var != null) {
                dv1 b = dv1.b(i, min, a87Var);
                if (b.i != null) {
                    as1 as1Var = this.w0.a0;
                    if (as1Var != null && as1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.cc(a87Var, b);
                        as1 as1Var2 = this.w0.a0;
                        if (as1Var2 != null) {
                            as1Var2.o1();
                            return;
                        }
                        return;
                    }
                    ov1 ov1Var2 = this.w0;
                    ov1Var2.D5 = b;
                    ov1Var2.F5 = a87Var;
                    ov1Var2.x5 = new e87(ov1Var2.h != null, ov1Var2.Y7(), ae2.p0(this.w0.e));
                    ov1 ov1Var3 = this.w0;
                    ov1Var3.x5.f(ov1Var3.F5, ov1Var3.S6(a87Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = of4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    yk3 yk3Var = new yk3(j);
                    ov1 ov1Var4 = this.w0;
                    yk3Var.E2 = ov1Var4;
                    ov1Var4.presentFragment(yk3Var);
                }
            }
        }
    }

    @Override // qrb
    public final boolean a() {
        ov1 ov1Var;
        ov1 ov1Var2 = this.w0;
        if ((ov1Var2 != null && ov1Var2.a() == 489000) || (ov1Var = this.w0) == null) {
            return true;
        }
        if (!bh3.B(ov1Var.a()) && this.w0.Y7()) {
            return false;
        }
        lrb lrbVar = this.W;
        return lrbVar == null || ((yc2) lrbVar).getMessageObject() == null || ((yc2) this.W).getMessageObject().k == null || !((yc2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(ov1 ov1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = ov1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // qrb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        lrb lrbVar;
        ov1 ov1Var;
        TLRPC.Chat chat;
        ov1 ov1Var2 = this.w0;
        if (ov1Var2 == null || ov1Var2.a() != 489000) {
            ov1 ov1Var3 = this.w0;
            boolean z = (ov1Var3 != null && ov1Var3.Y7()) || !((lrbVar = this.W) == null || ((yc2) lrbVar).getMessageObject() == null || ((yc2) this.W).getMessageObject().k == null || !((yc2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (ov1Var = this.w0) != null && ov1Var.h == null) {
                lrb lrbVar2 = this.W;
                if (lrbVar2 != null) {
                    if (((yc2) lrbVar2).getMessageObject() != null && ((yc2) this.W).getMessageObject().D != 23 && !((yc2) this.W).getMessageObject().S4() && !((yc2) this.W).getMessageObject().z3() && (((yc2) this.W).getMessageObject().y2 == null || dq9.c(((yc2) this.W).getMessageObject()))) {
                        ov1Var = this.w0;
                    }
                }
                if (!ov1Var.getMessagesController().j4.A(this.w0.l6) && !ogc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || ae2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qrb
    public final int n() {
        ov1 ov1Var = this.w0;
        if (ov1Var == null) {
            return 0;
        }
        return ov1Var.ab;
    }

    @Override // qrb
    public final int o() {
        ov1 ov1Var = this.w0;
        if (ov1Var == null) {
            return 0;
        }
        return (int) ov1Var.R9;
    }

    @Override // qrb
    public final ysb p() {
        ov1 ov1Var = this.w0;
        if (ov1Var != null) {
            return ov1Var.Da;
        }
        return null;
    }

    @Override // qrb
    public final int s(int i) {
        return ctb.v0(i, this.w0.Da);
    }
}
