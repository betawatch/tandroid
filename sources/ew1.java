// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ew1 extends iod {
    public qx1 w0;

    @Override // tod
    public final void H(int i, int i2, hh7 hh7Var) {
        a aVar;
        a aVar2;
        ch7 d7;
        qx1 qx1Var = this.w0;
        if (qx1Var != null) {
            int min = Math.min(i2, qx1Var.getMessagesController().r4.d2.f() + i);
            if (hh7Var.g1() != 0 && (d7 = this.w0.d7(hh7Var.g1())) != null && !d7.i) {
                hh7Var = d7.h;
            }
            if (hh7Var != null) {
                fx1 b = fx1.b(i, min, hh7Var);
                if (b.i != null) {
                    du1 du1Var = this.w0.e0;
                    if (du1Var != null && du1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.tc(hh7Var, b);
                        du1 du1Var2 = this.w0.e0;
                        if (du1Var2 != null) {
                            du1Var2.u1();
                            return;
                        }
                        return;
                    }
                    qx1 qx1Var2 = this.w0;
                    qx1Var2.I5 = b;
                    qx1Var2.K5 = hh7Var;
                    qx1Var2.C5 = new lh7(qx1Var2.h != null, qx1Var2.i8(), xg2.p0(this.w0.e));
                    qx1 qx1Var3 = this.w0;
                    qx1Var3.C5.f(qx1Var3.K5, qx1Var3.d7(hh7Var.g1()), this.w0.a(), this.w0.I5);
                    Bundle k = jl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    yp3 yp3Var = new yp3(k);
                    qx1 qx1Var4 = this.w0;
                    yp3Var.H2 = qx1Var4;
                    qx1Var4.presentFragment(yp3Var);
                }
            }
        }
    }

    @Override // tod
    public final boolean a() {
        qx1 qx1Var;
        qx1 qx1Var2 = this.w0;
        if ((qx1Var2 != null && qx1Var2.a() == 489000) || (qx1Var = this.w0) == null) {
            return true;
        }
        if (!cm3.B(qx1Var.a()) && this.w0.i8()) {
            return false;
        }
        ood oodVar = this.W;
        return oodVar == null || ((vf2) oodVar).getMessageObject() == null || ((vf2) this.W).getMessageObject().k == null || !((vf2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(qx1 qx1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = qx1Var;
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
    @Override // tod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        ood oodVar;
        qx1 qx1Var;
        TLRPC.Chat chat;
        qx1 qx1Var2 = this.w0;
        if (qx1Var2 == null || qx1Var2.a() != 489000) {
            qx1 qx1Var3 = this.w0;
            boolean z = (qx1Var3 != null && qx1Var3.i8()) || !((oodVar = this.W) == null || ((vf2) oodVar).getMessageObject() == null || ((vf2) this.W).getMessageObject().k == null || !((vf2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (qx1Var = this.w0) != null && qx1Var.h == null) {
                ood oodVar2 = this.W;
                if (oodVar2 != null) {
                    if (((vf2) oodVar2).getMessageObject() != null && ((vf2) this.W).getMessageObject().D != 23) {
                        if (((vf2) this.W).getMessageObject().f5()) {
                            hh7 messageObject = ((vf2) this.W).getMessageObject();
                            if (hh7.I2(messageObject.k) && !messageObject.M2 && messageObject.f5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((vf2) this.W).getMessageObject().L3() && (((vf2) this.W).getMessageObject().z2 == null || r1a.c(((vf2) this.W).getMessageObject()))) {
                            qx1Var = this.w0;
                        }
                    }
                }
                if (!qx1Var.getMessagesController().o4.C(this.w0.q6) && !nee.C(this.w0.q6) && (!z || (chat = this.w0.e) == null || xg2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tod
    public final int n() {
        qx1 qx1Var = this.w0;
        if (qx1Var == null) {
            return 0;
        }
        return qx1Var.kb;
    }

    @Override // tod
    public final int o() {
        qx1 qx1Var = this.w0;
        if (qx1Var == null) {
            return 0;
        }
        return (int) qx1Var.Y9;
    }

    @Override // tod
    public final bqd p() {
        qx1 qx1Var = this.w0;
        if (qx1Var != null) {
            return qx1Var.Na;
        }
        return null;
    }

    @Override // tod
    public final int s(int i) {
        return fqd.u0(i, this.w0.Na);
    }
}
