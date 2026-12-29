// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ru1 extends zje {
    public yv1 w0;

    @Override // kke
    public final void H(int i, int i2, dc7 dc7Var) {
        a aVar;
        a aVar2;
        xb7 d7;
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            int min = Math.min(i2, yv1Var.getMessagesController().r4.f2.f() + i);
            if (dc7Var.h1() != 0 && (d7 = this.w0.d7(dc7Var.h1())) != null && !d7.i) {
                dc7Var = d7.h;
            }
            if (dc7Var != null) {
                pv1 b = pv1.b(i, min, dc7Var);
                if (b.i != null) {
                    ts1 ts1Var = this.w0.e0;
                    if (ts1Var != null && ts1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.vc(dc7Var, b);
                        ts1 ts1Var2 = this.w0.e0;
                        if (ts1Var2 != null) {
                            ts1Var2.u1();
                            return;
                        }
                        return;
                    }
                    yv1 yv1Var2 = this.w0;
                    yv1Var2.I5 = b;
                    yv1Var2.K5 = dc7Var;
                    yv1Var2.C5 = new hc7(yv1Var2.h != null, yv1Var2.i8(), qe2.p0(this.w0.e));
                    yv1 yv1Var3 = this.w0;
                    yv1Var3.C5.f(yv1Var3.K5, yv1Var3.d7(dc7Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    an3 an3Var = new an3(k);
                    yv1 yv1Var4 = this.w0;
                    an3Var.H2 = yv1Var4;
                    yv1Var4.presentFragment(an3Var);
                }
            }
        }
    }

    @Override // kke
    public final boolean a() {
        yv1 yv1Var;
        yv1 yv1Var2 = this.w0;
        if ((yv1Var2 != null && yv1Var2.a() == 489000) || (yv1Var = this.w0) == null) {
            return true;
        }
        if (!gj3.B(yv1Var.a()) && this.w0.i8()) {
            return false;
        }
        fke fkeVar = this.W;
        return fkeVar == null || ((pd2) fkeVar).getMessageObject() == null || ((pd2) this.W).getMessageObject().k == null || !((pd2) this.W).getMessageObject().k.noforwards;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        if (android.text.TextUtils.equals(r3.message, r3.voiceTranscription) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r3.D9.q0 == false) goto L50;
     */
    @Override // kke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        fke fkeVar;
        yv1 yv1Var;
        bxb bxbVar;
        yv1 yv1Var2 = this.w0;
        if (yv1Var2 == null || yv1Var2.a() != 489000) {
            yv1 yv1Var3 = this.w0;
            boolean z = (yv1Var3 != null && yv1Var3.i8()) || !((fkeVar = this.W) == null || ((pd2) fkeVar).getMessageObject() == null || ((pd2) this.W).getMessageObject().k == null || !((pd2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (yv1Var = this.w0) != null && yv1Var.h == null) {
                fke fkeVar2 = this.W;
                if (fkeVar2 != null) {
                    if (((pd2) fkeVar2).getMessageObject() != null && ((pd2) this.W).getMessageObject().D != 23) {
                        if (((pd2) this.W).getMessageObject().h5()) {
                            dc7 messageObject = ((pd2) this.W).getMessageObject();
                            if (dc7.K2(messageObject.k) && !messageObject.M2 && messageObject.h5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((pd2) this.W).getMessageObject().N3() && (((pd2) this.W).getMessageObject().z2 == null || cv9.c(((pd2) this.W).getMessageObject()))) {
                            yv1Var = this.w0;
                        }
                    }
                }
                if (!yv1Var.getMessagesController().o4.F(this.w0.q6) && !faf.C(this.w0.q6) && (!z || (bxbVar = this.w0.e) == null || qe2.B(bxbVar))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(yv1 yv1Var) {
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

    @Override // kke
    public final int n() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return yv1Var.kb;
    }

    @Override // kke
    public final int o() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return (int) yv1Var.Y9;
    }

    @Override // kke
    public final ule p() {
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            return yv1Var.Na;
        }
        return null;
    }

    @Override // kke
    public final int s(int i) {
        return yle.u0(i, this.w0.Na);
    }
}
