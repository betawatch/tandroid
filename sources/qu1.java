// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qu1 extends ntb {
    public bw1 w0;

    @Override // ytb
    public final void H(int i, int i2, e97 e97Var) {
        a aVar;
        a aVar2;
        z87 T6;
        bw1 bw1Var = this.w0;
        if (bw1Var != null) {
            int min = Math.min(i2, bw1Var.getMessagesController().n4.Y1.f() + i);
            if (e97Var.d1() != 0 && (T6 = this.w0.T6(e97Var.d1())) != null && !T6.i) {
                e97Var = T6.h;
            }
            if (e97Var != null) {
                qv1 b = qv1.b(i, min, e97Var);
                if (b.i != null) {
                    ns1 ns1Var = this.w0.a0;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.ec(e97Var, b);
                        ns1 ns1Var2 = this.w0.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.n1();
                            return;
                        }
                        return;
                    }
                    bw1 bw1Var2 = this.w0;
                    bw1Var2.D5 = b;
                    bw1Var2.F5 = e97Var;
                    bw1Var2.x5 = new i97(bw1Var2.h != null, bw1Var2.Z7(), ne2.p0(this.w0.e));
                    bw1 bw1Var3 = this.w0;
                    bw1Var3.x5.f(bw1Var3.F5, bw1Var3.T6(e97Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = tg4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    rl3 rl3Var = new rl3(j);
                    bw1 bw1Var4 = this.w0;
                    rl3Var.E2 = bw1Var4;
                    bw1Var4.presentFragment(rl3Var);
                }
            }
        }
    }

    @Override // ytb
    public final boolean a() {
        bw1 bw1Var;
        bw1 bw1Var2 = this.w0;
        if ((bw1Var2 != null && bw1Var2.a() == 489000) || (bw1Var = this.w0) == null) {
            return true;
        }
        if (!uh3.B(bw1Var.a()) && this.w0.Z7()) {
            return false;
        }
        ttb ttbVar = this.W;
        return ttbVar == null || ((ld2) ttbVar).getMessageObject() == null || ((ld2) this.W).getMessageObject().k == null || !((ld2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(bw1 bw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = bw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // ytb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        ttb ttbVar;
        bw1 bw1Var;
        TLRPC.Chat chat;
        bw1 bw1Var2 = this.w0;
        if (bw1Var2 == null || bw1Var2.a() != 489000) {
            bw1 bw1Var3 = this.w0;
            boolean z = (bw1Var3 != null && bw1Var3.Z7()) || !((ttbVar = this.W) == null || ((ld2) ttbVar).getMessageObject() == null || ((ld2) this.W).getMessageObject().k == null || !((ld2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (bw1Var = this.w0) != null && bw1Var.h == null) {
                ttb ttbVar2 = this.W;
                if (ttbVar2 != null) {
                    if (((ld2) ttbVar2).getMessageObject() != null && ((ld2) this.W).getMessageObject().D != 23 && !((ld2) this.W).getMessageObject().T4() && !((ld2) this.W).getMessageObject().A3() && (((ld2) this.W).getMessageObject().y2 == null || zr9.c(((ld2) this.W).getMessageObject()))) {
                        bw1Var = this.w0;
                    }
                }
                if (!bw1Var.getMessagesController().l4.B(this.w0.l6) && !bjc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || ne2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ytb
    public final int n() {
        bw1 bw1Var = this.w0;
        if (bw1Var == null) {
            return 0;
        }
        return bw1Var.ab;
    }

    @Override // ytb
    public final int o() {
        bw1 bw1Var = this.w0;
        if (bw1Var == null) {
            return 0;
        }
        return (int) bw1Var.R9;
    }

    @Override // ytb
    public final hvb p() {
        bw1 bw1Var = this.w0;
        if (bw1Var != null) {
            return bw1Var.Da;
        }
        return null;
    }

    @Override // ytb
    public final int s(int i) {
        return lvb.v0(i, this.w0.Da);
    }
}
