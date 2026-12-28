// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qu1 extends dhe {
    public yv1 w0;

    @Override // ohe
    public final void H(int i, int i2, xa7 xa7Var) {
        a aVar;
        a aVar2;
        ra7 d7;
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            int min = Math.min(i2, yv1Var.getMessagesController().r4.d2.f() + i);
            if (xa7Var.h1() != 0 && (d7 = this.w0.d7(xa7Var.h1())) != null && !d7.i) {
                xa7Var = d7.h;
            }
            if (xa7Var != null) {
                pv1 b = pv1.b(i, min, xa7Var);
                if (b.i != null) {
                    rs1 rs1Var = this.w0.e0;
                    if (rs1Var != null && rs1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.tc(xa7Var, b);
                        rs1 rs1Var2 = this.w0.e0;
                        if (rs1Var2 != null) {
                            rs1Var2.u1();
                            return;
                        }
                        return;
                    }
                    yv1 yv1Var2 = this.w0;
                    yv1Var2.I5 = b;
                    yv1Var2.K5 = xa7Var;
                    yv1Var2.C5 = new bb7(yv1Var2.h != null, yv1Var2.i8(), pe2.p0(this.w0.e));
                    yv1 yv1Var3 = this.w0;
                    yv1Var3.C5.f(yv1Var3.K5, yv1Var3.d7(xa7Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    zm3 zm3Var = new zm3(k);
                    yv1 yv1Var4 = this.w0;
                    zm3Var.H2 = yv1Var4;
                    yv1Var4.presentFragment(zm3Var);
                }
            }
        }
    }

    @Override // ohe
    public final boolean a() {
        yv1 yv1Var;
        yv1 yv1Var2 = this.w0;
        if ((yv1Var2 != null && yv1Var2.a() == 489000) || (yv1Var = this.w0) == null) {
            return true;
        }
        if (!fj3.B(yv1Var.a()) && this.w0.i8()) {
            return false;
        }
        jhe jheVar = this.W;
        return jheVar == null || ((od2) jheVar).getMessageObject() == null || ((od2) this.W).getMessageObject().k == null || !((od2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(yv1 yv1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = yv1Var;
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
    @Override // ohe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        jhe jheVar;
        yv1 yv1Var;
        tub tubVar;
        yv1 yv1Var2 = this.w0;
        if (yv1Var2 == null || yv1Var2.a() != 489000) {
            yv1 yv1Var3 = this.w0;
            boolean z = (yv1Var3 != null && yv1Var3.i8()) || !((jheVar = this.W) == null || ((od2) jheVar).getMessageObject() == null || ((od2) this.W).getMessageObject().k == null || !((od2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (yv1Var = this.w0) != null && yv1Var.h == null) {
                jhe jheVar2 = this.W;
                if (jheVar2 != null) {
                    if (((od2) jheVar2).getMessageObject() != null && ((od2) this.W).getMessageObject().D != 23) {
                        if (((od2) this.W).getMessageObject().g5()) {
                            xa7 messageObject = ((od2) this.W).getMessageObject();
                            if (xa7.J2(messageObject.k) && !messageObject.M2 && messageObject.g5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((od2) this.W).getMessageObject().M3() && (((od2) this.W).getMessageObject().z2 == null || jt9.c(((od2) this.W).getMessageObject()))) {
                            yv1Var = this.w0;
                        }
                    }
                }
                if (!yv1Var.getMessagesController().o4.C(this.w0.q6) && !n6f.C(this.w0.q6) && (!z || (tubVar = this.w0.e) == null || pe2.B(tubVar))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ohe
    public final int n() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return yv1Var.kb;
    }

    @Override // ohe
    public final int o() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return (int) yv1Var.Y9;
    }

    @Override // ohe
    public final wie p() {
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            return yv1Var.Na;
        }
        return null;
    }

    @Override // ohe
    public final int s(int i) {
        return aje.u0(i, this.w0.Na);
    }
}
