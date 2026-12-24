// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mw1 extends n6c {
    public yx1 w0;

    @Override // y6c
    public final void H(int i, int i2, fi7 fi7Var) {
        a aVar;
        a aVar2;
        ai7 a7;
        yx1 yx1Var = this.w0;
        if (yx1Var != null) {
            int min = Math.min(i2, yx1Var.getMessagesController().r4.c2.f() + i);
            if (fi7Var.g1() != 0 && (a7 = this.w0.a7(fi7Var.g1())) != null && !a7.i) {
                fi7Var = a7.h;
            }
            if (fi7Var != null) {
                nx1 b = nx1.b(i, min, fi7Var);
                if (b.i != null) {
                    lu1 lu1Var = this.w0.e0;
                    if (lu1Var != null && lu1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.R5(false);
                            }
                        }
                        this.w0.pc(fi7Var, b);
                        lu1 lu1Var2 = this.w0.e0;
                        if (lu1Var2 != null) {
                            lu1Var2.u1();
                            return;
                        }
                        return;
                    }
                    yx1 yx1Var2 = this.w0;
                    yx1Var2.H5 = b;
                    yx1Var2.J5 = fi7Var;
                    yx1Var2.B5 = new ji7(yx1Var2.h != null, yx1Var2.e8(), hh2.p0(this.w0.e));
                    yx1 yx1Var3 = this.w0;
                    yx1Var3.B5.f(yx1Var3.J5, yx1Var3.a7(fi7Var.g1()), this.w0.a(), this.w0.H5);
                    Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    gq3 gq3Var = new gq3(k);
                    yx1 yx1Var4 = this.w0;
                    gq3Var.H2 = yx1Var4;
                    yx1Var4.presentFragment(gq3Var);
                }
            }
        }
    }

    @Override // y6c
    public final boolean a() {
        yx1 yx1Var;
        yx1 yx1Var2 = this.w0;
        if ((yx1Var2 != null && yx1Var2.a() == 489000) || (yx1Var = this.w0) == null) {
            return true;
        }
        if (!km3.B(yx1Var.a()) && this.w0.e8()) {
            return false;
        }
        t6c t6cVar = this.W;
        return t6cVar == null || ((eg2) t6cVar).getMessageObject() == null || ((eg2) this.W).getMessageObject().k == null || !((eg2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(yx1 yx1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = yx1Var;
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
    @Override // y6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        t6c t6cVar;
        yx1 yx1Var;
        TLRPC.Chat chat;
        yx1 yx1Var2 = this.w0;
        if (yx1Var2 == null || yx1Var2.a() != 489000) {
            yx1 yx1Var3 = this.w0;
            boolean z = (yx1Var3 != null && yx1Var3.e8()) || !((t6cVar = this.W) == null || ((eg2) t6cVar).getMessageObject() == null || ((eg2) this.W).getMessageObject().k == null || !((eg2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (yx1Var = this.w0) != null && yx1Var.h == null) {
                t6c t6cVar2 = this.W;
                if (t6cVar2 != null) {
                    if (((eg2) t6cVar2).getMessageObject() != null && ((eg2) this.W).getMessageObject().D != 23) {
                        if (((eg2) this.W).getMessageObject().f5()) {
                            fi7 messageObject = ((eg2) this.W).getMessageObject();
                            if (fi7.I2(messageObject.k) && !messageObject.M2 && messageObject.f5()) {
                                TLRPC.Message message = messageObject.k;
                            }
                        }
                        if (!((eg2) this.W).getMessageObject().L3() && (((eg2) this.W).getMessageObject().z2 == null || x2a.c(((eg2) this.W).getMessageObject()))) {
                            yx1Var = this.w0;
                        }
                    }
                }
                if (!yx1Var.getMessagesController().o4.B(this.w0.p6) && !uwc.C(this.w0.p6) && (!z || (chat = this.w0.e) == null || hh2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // y6c
    public final int n() {
        yx1 yx1Var = this.w0;
        if (yx1Var == null) {
            return 0;
        }
        return yx1Var.jb;
    }

    @Override // y6c
    public final int o() {
        yx1 yx1Var = this.w0;
        if (yx1Var == null) {
            return 0;
        }
        return (int) yx1Var.X9;
    }

    @Override // y6c
    public final h8c p() {
        yx1 yx1Var = this.w0;
        if (yx1Var != null) {
            return yx1Var.Ma;
        }
        return null;
    }

    @Override // y6c
    public final int s(int i) {
        return l8c.u0(i, this.w0.Ma);
    }
}
