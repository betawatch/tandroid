// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kw1 extends g5c {
    public wx1 w0;

    @Override // r5c
    public final void H(int i, int i2, qh7 qh7Var) {
        a aVar;
        a aVar2;
        lh7 a7;
        wx1 wx1Var = this.w0;
        if (wx1Var != null) {
            int min = Math.min(i2, wx1Var.getMessagesController().r4.c2.f() + i);
            if (qh7Var.g1() != 0 && (a7 = this.w0.a7(qh7Var.g1())) != null && !a7.i) {
                qh7Var = a7.h;
            }
            if (qh7Var != null) {
                lx1 b = lx1.b(i, min, qh7Var);
                if (b.i != null) {
                    ju1 ju1Var = this.w0.e0;
                    if (ju1Var != null && ju1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.E()) {
                                this.w0.R5(false);
                            }
                        }
                        this.w0.qc(qh7Var, b);
                        ju1 ju1Var2 = this.w0.e0;
                        if (ju1Var2 != null) {
                            ju1Var2.u1();
                            return;
                        }
                        return;
                    }
                    wx1 wx1Var2 = this.w0;
                    wx1Var2.H5 = b;
                    wx1Var2.J5 = qh7Var;
                    wx1Var2.B5 = new uh7(wx1Var2.h != null, wx1Var2.f8(), fh2.p0(this.w0.e));
                    wx1 wx1Var3 = this.w0;
                    wx1Var3.B5.f(wx1Var3.J5, wx1Var3.a7(qh7Var.g1()), this.w0.a(), this.w0.H5);
                    Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    eq3 eq3Var = new eq3(k);
                    wx1 wx1Var4 = this.w0;
                    eq3Var.H2 = wx1Var4;
                    wx1Var4.presentFragment(eq3Var);
                }
            }
        }
    }

    @Override // r5c
    public final boolean a() {
        wx1 wx1Var;
        wx1 wx1Var2 = this.w0;
        if ((wx1Var2 != null && wx1Var2.a() == 489000) || (wx1Var = this.w0) == null) {
            return true;
        }
        if (!im3.B(wx1Var.a()) && this.w0.f8()) {
            return false;
        }
        m5c m5cVar = this.W;
        return m5cVar == null || ((dg2) m5cVar).getMessageObject() == null || ((dg2) this.W).getMessageObject().k == null || !((dg2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(wx1 wx1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = wx1Var;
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
    
        if (r3.C9.q0 == false) goto L50;
     */
    @Override // r5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        m5c m5cVar;
        wx1 wx1Var;
        TLRPC.Chat chat;
        wx1 wx1Var2 = this.w0;
        if (wx1Var2 == null || wx1Var2.a() != 489000) {
            wx1 wx1Var3 = this.w0;
            boolean z = (wx1Var3 != null && wx1Var3.f8()) || !((m5cVar = this.W) == null || ((dg2) m5cVar).getMessageObject() == null || ((dg2) this.W).getMessageObject().k == null || !((dg2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (wx1Var = this.w0) != null && wx1Var.h == null) {
                m5c m5cVar2 = this.W;
                if (m5cVar2 != null) {
                    if (((dg2) m5cVar2).getMessageObject() != null && ((dg2) this.W).getMessageObject().D != 23) {
                        if (((dg2) this.W).getMessageObject().f5()) {
                            qh7 messageObject = ((dg2) this.W).getMessageObject();
                            if (qh7.I2(messageObject.k) && !messageObject.M2 && messageObject.f5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((dg2) this.W).getMessageObject().L3() && (((dg2) this.W).getMessageObject().z2 == null || w1a.c(((dg2) this.W).getMessageObject()))) {
                            wx1Var = this.w0;
                        }
                    }
                }
                if (!wx1Var.getMessagesController().o4.B(this.w0.p6) && !lvc.C(this.w0.p6) && (!z || (chat = this.w0.e) == null || fh2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // r5c
    public final int n() {
        wx1 wx1Var = this.w0;
        if (wx1Var == null) {
            return 0;
        }
        return wx1Var.jb;
    }

    @Override // r5c
    public final int o() {
        wx1 wx1Var = this.w0;
        if (wx1Var == null) {
            return 0;
        }
        return (int) wx1Var.X9;
    }

    @Override // r5c
    public final z6c p() {
        wx1 wx1Var = this.w0;
        if (wx1Var != null) {
            return wx1Var.Ma;
        }
        return null;
    }

    @Override // r5c
    public final int s(int i) {
        return d7c.u0(i, this.w0.Ma);
    }
}
