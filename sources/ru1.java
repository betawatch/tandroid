// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ru1 extends asb {
    public cw1 w0;

    @Override // lsb
    public final void H(int i, int i2, u87 u87Var) {
        a aVar;
        a aVar2;
        p87 T6;
        cw1 cw1Var = this.w0;
        if (cw1Var != null) {
            int min = Math.min(i2, cw1Var.getMessagesController().n4.X1.f() + i);
            if (u87Var.d1() != 0 && (T6 = this.w0.T6(u87Var.d1())) != null && !T6.i) {
                u87Var = T6.h;
            }
            if (u87Var != null) {
                rv1 b = rv1.b(i, min, u87Var);
                if (b.i != null) {
                    os1 os1Var = this.w0.a0;
                    if (os1Var != null && os1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.B()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.dc(u87Var, b);
                        os1 os1Var2 = this.w0.a0;
                        if (os1Var2 != null) {
                            os1Var2.n1();
                            return;
                        }
                        return;
                    }
                    cw1 cw1Var2 = this.w0;
                    cw1Var2.D5 = b;
                    cw1Var2.F5 = u87Var;
                    cw1Var2.x5 = new y87(cw1Var2.h != null, cw1Var2.Z7(), oe2.p0(this.w0.e));
                    cw1 cw1Var3 = this.w0;
                    cw1Var3.x5.f(cw1Var3.F5, cw1Var3.T6(u87Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    sl3 sl3Var = new sl3(j);
                    cw1 cw1Var4 = this.w0;
                    sl3Var.E2 = cw1Var4;
                    cw1Var4.presentFragment(sl3Var);
                }
            }
        }
    }

    @Override // lsb
    public final boolean a() {
        cw1 cw1Var;
        cw1 cw1Var2 = this.w0;
        if ((cw1Var2 != null && cw1Var2.a() == 489000) || (cw1Var = this.w0) == null) {
            return true;
        }
        if (!vh3.B(cw1Var.a()) && this.w0.Z7()) {
            return false;
        }
        gsb gsbVar = this.W;
        return gsbVar == null || ((md2) gsbVar).getMessageObject() == null || ((md2) this.W).getMessageObject().k == null || !((md2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(cw1 cw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = cw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // lsb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        gsb gsbVar;
        cw1 cw1Var;
        TLRPC.Chat chat;
        cw1 cw1Var2 = this.w0;
        if (cw1Var2 == null || cw1Var2.a() != 489000) {
            cw1 cw1Var3 = this.w0;
            boolean z = (cw1Var3 != null && cw1Var3.Z7()) || !((gsbVar = this.W) == null || ((md2) gsbVar).getMessageObject() == null || ((md2) this.W).getMessageObject().k == null || !((md2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (cw1Var = this.w0) != null && cw1Var.h == null) {
                gsb gsbVar2 = this.W;
                if (gsbVar2 != null) {
                    if (((md2) gsbVar2).getMessageObject() != null && ((md2) this.W).getMessageObject().D != 23 && !((md2) this.W).getMessageObject().T4() && !((md2) this.W).getMessageObject().A3() && (((md2) this.W).getMessageObject().y2 == null || vq9.c(((md2) this.W).getMessageObject()))) {
                        cw1Var = this.w0;
                    }
                }
                if (!cw1Var.getMessagesController().l4.A(this.w0.l6) && !mhc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || oe2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // lsb
    public final int n() {
        cw1 cw1Var = this.w0;
        if (cw1Var == null) {
            return 0;
        }
        return cw1Var.ab;
    }

    @Override // lsb
    public final int o() {
        cw1 cw1Var = this.w0;
        if (cw1Var == null) {
            return 0;
        }
        return (int) cw1Var.R9;
    }

    @Override // lsb
    public final stb p() {
        cw1 cw1Var = this.w0;
        if (cw1Var != null) {
            return cw1Var.Da;
        }
        return null;
    }

    @Override // lsb
    public final int s(int i) {
        return wtb.v0(i, this.w0.Da);
    }
}
