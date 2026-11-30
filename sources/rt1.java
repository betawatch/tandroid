// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rt1 extends zpb {
    public cv1 w0;

    @Override // kqb
    public final void H(int i, int i2, a77 a77Var) {
        a aVar;
        a aVar2;
        v67 S6;
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            int min = Math.min(i2, cv1Var.getMessagesController().l4.W1.f() + i);
            if (a77Var.c1() != 0 && (S6 = this.w0.S6(a77Var.c1())) != null && !S6.i) {
                a77Var = S6.h;
            }
            if (a77Var != null) {
                ru1 b = ru1.b(i, min, a77Var);
                if (b.i != null) {
                    pr1 pr1Var = this.w0.a0;
                    if (pr1Var != null && pr1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.y()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.dc(a77Var, b);
                        pr1 pr1Var2 = this.w0.a0;
                        if (pr1Var2 != null) {
                            pr1Var2.o1();
                            return;
                        }
                        return;
                    }
                    cv1 cv1Var2 = this.w0;
                    cv1Var2.D5 = b;
                    cv1Var2.F5 = a77Var;
                    cv1Var2.x5 = new e77(cv1Var2.h != null, cv1Var2.Y7(), gd2.p0(this.w0.e));
                    cv1 cv1Var3 = this.w0;
                    cv1Var3.x5.f(cv1Var3.F5, cv1Var3.S6(a77Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    gk3 gk3Var = new gk3(j);
                    cv1 cv1Var4 = this.w0;
                    gk3Var.E2 = cv1Var4;
                    cv1Var4.presentFragment(gk3Var);
                }
            }
        }
    }

    @Override // kqb
    public final boolean a() {
        cv1 cv1Var;
        cv1 cv1Var2 = this.w0;
        if ((cv1Var2 != null && cv1Var2.a() == 489000) || (cv1Var = this.w0) == null) {
            return true;
        }
        if (!ig3.B(cv1Var.a()) && this.w0.Y7()) {
            return false;
        }
        fqb fqbVar = this.W;
        return fqbVar == null || ((fc2) fqbVar).getMessageObject() == null || ((fc2) this.W).getMessageObject().k == null || !((fc2) this.W).getMessageObject().k.noforwards;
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
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // kqb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        fqb fqbVar;
        cv1 cv1Var;
        TLRPC.Chat chat;
        cv1 cv1Var2 = this.w0;
        if (cv1Var2 == null || cv1Var2.a() != 489000) {
            cv1 cv1Var3 = this.w0;
            boolean z = (cv1Var3 != null && cv1Var3.Y7()) || !((fqbVar = this.W) == null || ((fc2) fqbVar).getMessageObject() == null || ((fc2) this.W).getMessageObject().k == null || !((fc2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (cv1Var = this.w0) != null && cv1Var.h == null) {
                fqb fqbVar2 = this.W;
                if (fqbVar2 != null) {
                    if (((fc2) fqbVar2).getMessageObject() != null && ((fc2) this.W).getMessageObject().D != 23 && !((fc2) this.W).getMessageObject().S4() && !((fc2) this.W).getMessageObject().z3() && (((fc2) this.W).getMessageObject().y2 == null || ap9.c(((fc2) this.W).getMessageObject()))) {
                        cv1Var = this.w0;
                    }
                }
                if (!cv1Var.getMessagesController().j4.A(this.w0.l6) && !jfc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || gd2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kqb
    public final int n() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return cv1Var.ab;
    }

    @Override // kqb
    public final int o() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return (int) cv1Var.R9;
    }

    @Override // kqb
    public final trb p() {
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            return cv1Var.Da;
        }
        return null;
    }

    @Override // kqb
    public final int s(int i) {
        return xrb.v0(i, this.w0.Da);
    }
}
