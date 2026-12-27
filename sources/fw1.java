// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fw1 extends rpd {
    public rx1 w0;

    @Override // cqd
    public final void H(int i, int i2, vh7 vh7Var) {
        a aVar;
        a aVar2;
        qh7 d7;
        rx1 rx1Var = this.w0;
        if (rx1Var != null) {
            int min = Math.min(i2, rx1Var.getMessagesController().r4.e2.f() + i);
            if (vh7Var.g1() != 0 && (d7 = this.w0.d7(vh7Var.g1())) != null && !d7.i) {
                vh7Var = d7.h;
            }
            if (vh7Var != null) {
                gx1 b = gx1.b(i, min, vh7Var);
                if (b.i != null) {
                    eu1 eu1Var = this.w0.e0;
                    if (eu1Var != null && eu1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.tc(vh7Var, b);
                        eu1 eu1Var2 = this.w0.e0;
                        if (eu1Var2 != null) {
                            eu1Var2.u1();
                            return;
                        }
                        return;
                    }
                    rx1 rx1Var2 = this.w0;
                    rx1Var2.I5 = b;
                    rx1Var2.K5 = vh7Var;
                    rx1Var2.C5 = new zh7(rx1Var2.h != null, rx1Var2.i8(), yg2.p0(this.w0.e));
                    rx1 rx1Var3 = this.w0;
                    rx1Var3.C5.f(rx1Var3.K5, rx1Var3.d7(vh7Var.g1()), this.w0.a(), this.w0.I5);
                    Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    zp3 zp3Var = new zp3(k);
                    rx1 rx1Var4 = this.w0;
                    zp3Var.H2 = rx1Var4;
                    rx1Var4.presentFragment(zp3Var);
                }
            }
        }
    }

    @Override // cqd
    public final boolean a() {
        rx1 rx1Var;
        rx1 rx1Var2 = this.w0;
        if ((rx1Var2 != null && rx1Var2.a() == 489000) || (rx1Var = this.w0) == null) {
            return true;
        }
        if (!dm3.B(rx1Var.a()) && this.w0.i8()) {
            return false;
        }
        xpd xpdVar = this.W;
        return xpdVar == null || ((wf2) xpdVar).getMessageObject() == null || ((wf2) this.W).getMessageObject().k == null || !((wf2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(rx1 rx1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = rx1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        if (android.text.TextUtils.equals(r3.message, r3.voiceTranscription) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r3.D9.q0 == false) goto L50;
     */
    @Override // cqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        xpd xpdVar;
        rx1 rx1Var;
        TLRPC.Chat chat;
        rx1 rx1Var2 = this.w0;
        if (rx1Var2 == null || rx1Var2.a() != 489000) {
            rx1 rx1Var3 = this.w0;
            boolean z = (rx1Var3 != null && rx1Var3.i8()) || !((xpdVar = this.W) == null || ((wf2) xpdVar).getMessageObject() == null || ((wf2) this.W).getMessageObject().k == null || !((wf2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (rx1Var = this.w0) != null && rx1Var.h == null) {
                xpd xpdVar2 = this.W;
                if (xpdVar2 != null) {
                    if (((wf2) xpdVar2).getMessageObject() != null && ((wf2) this.W).getMessageObject().D != 23) {
                        if (((wf2) this.W).getMessageObject().f5()) {
                            vh7 messageObject = ((wf2) this.W).getMessageObject();
                            if (vh7.I2(messageObject.k) && !messageObject.M2 && messageObject.f5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((wf2) this.W).getMessageObject().L3() && (((wf2) this.W).getMessageObject().z2 == null || q2a.c(((wf2) this.W).getMessageObject()))) {
                            rx1Var = this.w0;
                        }
                    }
                }
                if (!rx1Var.getMessagesController().o4.C(this.w0.q6) && !zfe.C(this.w0.q6) && (!z || (chat = this.w0.e) == null || yg2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cqd
    public final int n() {
        rx1 rx1Var = this.w0;
        if (rx1Var == null) {
            return 0;
        }
        return rx1Var.kb;
    }

    @Override // cqd
    public final int o() {
        rx1 rx1Var = this.w0;
        if (rx1Var == null) {
            return 0;
        }
        return (int) rx1Var.Y9;
    }

    @Override // cqd
    public final krd p() {
        rx1 rx1Var = this.w0;
        if (rx1Var != null) {
            return rx1Var.Na;
        }
        return null;
    }

    @Override // cqd
    public final int s(int i) {
        return ord.u0(i, this.w0.Na);
    }
}
