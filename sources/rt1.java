// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rt1 extends rob {
    public cv1 w0;

    @Override // cpb
    public final void H(int i, int i2, y57 y57Var) {
        a aVar;
        a aVar2;
        t57 S6;
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            int min = Math.min(i2, cv1Var.getMessagesController().l4.V1.f() + i);
            if (y57Var.c1() != 0 && (S6 = this.w0.S6(y57Var.c1())) != null && !S6.i) {
                y57Var = S6.h;
            }
            if (y57Var != null) {
                ru1 b = ru1.b(i, min, y57Var);
                if (b.i != null) {
                    pr1 pr1Var = this.w0.a0;
                    if (pr1Var != null && pr1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.z()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.dc(y57Var, b);
                        pr1 pr1Var2 = this.w0.a0;
                        if (pr1Var2 != null) {
                            pr1Var2.o1();
                            return;
                        }
                        return;
                    }
                    cv1 cv1Var2 = this.w0;
                    cv1Var2.D5 = b;
                    cv1Var2.F5 = y57Var;
                    cv1Var2.x5 = new c67(cv1Var2.h != null, cv1Var2.Z7(), fd2.p0(this.w0.e));
                    cv1 cv1Var3 = this.w0;
                    cv1Var3.x5.f(cv1Var3.F5, cv1Var3.S6(y57Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    dk3 dk3Var = new dk3(j);
                    cv1 cv1Var4 = this.w0;
                    dk3Var.E2 = cv1Var4;
                    cv1Var4.presentFragment(dk3Var);
                }
            }
        }
    }

    @Override // cpb
    public final boolean a() {
        cv1 cv1Var;
        cv1 cv1Var2 = this.w0;
        if ((cv1Var2 != null && cv1Var2.a() == 489000) || (cv1Var = this.w0) == null) {
            return true;
        }
        if (!fg3.B(cv1Var.a()) && this.w0.Z7()) {
            return false;
        }
        xob xobVar = this.W;
        return xobVar == null || ((ec2) xobVar).getMessageObject() == null || ((ec2) this.W).getMessageObject().k == null || !((ec2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(cv1 cv1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = cv1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.v9.q0 == false) goto L42;
     */
    @Override // cpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        xob xobVar;
        cv1 cv1Var;
        TLRPC.Chat chat;
        cv1 cv1Var2 = this.w0;
        if (cv1Var2 == null || cv1Var2.a() != 489000) {
            cv1 cv1Var3 = this.w0;
            boolean z = (cv1Var3 != null && cv1Var3.Z7()) || !((xobVar = this.W) == null || ((ec2) xobVar).getMessageObject() == null || ((ec2) this.W).getMessageObject().k == null || !((ec2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (cv1Var = this.w0) != null && cv1Var.h == null) {
                xob xobVar2 = this.W;
                if (xobVar2 != null) {
                    if (((ec2) xobVar2).getMessageObject() != null && ((ec2) this.W).getMessageObject().D != 23 && !((ec2) this.W).getMessageObject().S4() && !((ec2) this.W).getMessageObject().z3() && (((ec2) this.W).getMessageObject().y2 == null || tn9.c(((ec2) this.W).getMessageObject()))) {
                        cv1Var = this.w0;
                    }
                }
                if (!cv1Var.getMessagesController().j4.A(this.w0.l6) && !cec.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || fd2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cpb
    public final int n() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return cv1Var.Za;
    }

    @Override // cpb
    public final int o() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return (int) cv1Var.Q9;
    }

    @Override // cpb
    public final kqb p() {
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            return cv1Var.Ca;
        }
        return null;
    }

    @Override // cpb
    public final int s(int i) {
        return pqb.v0(i, this.w0.Ca);
    }
}
