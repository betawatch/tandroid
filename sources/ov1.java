// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ov1 extends l4c {
    public zw1 w0;

    @Override // w4c
    public final void H(int i, int i2, ug7 ug7Var) {
        a aVar;
        a aVar2;
        pg7 Z6;
        zw1 zw1Var = this.w0;
        if (zw1Var != null) {
            int min = Math.min(i2, zw1Var.getMessagesController().q4.X1.f() + i);
            if (ug7Var.d1() != 0 && (Z6 = this.w0.Z6(ug7Var.d1())) != null && !Z6.i) {
                ug7Var = Z6.h;
            }
            if (ug7Var != null) {
                ow1 b = ow1.b(i, min, ug7Var);
                if (b.i != null) {
                    ot1 ot1Var = this.w0.d0;
                    if (ot1Var != null && ot1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.B()) {
                                this.w0.R5(false);
                            }
                        }
                        this.w0.kc(ug7Var, b);
                        ot1 ot1Var2 = this.w0.d0;
                        if (ot1Var2 != null) {
                            ot1Var2.q1();
                            return;
                        }
                        return;
                    }
                    zw1 zw1Var2 = this.w0;
                    zw1Var2.G5 = b;
                    zw1Var2.I5 = ug7Var;
                    zw1Var2.A5 = new yg7(zw1Var2.h != null, zw1Var2.d8(), dg2.p0(this.w0.e));
                    zw1 zw1Var3 = this.w0;
                    zw1Var3.A5.f(zw1Var3.I5, zw1Var3.Z6(ug7Var.d1()), this.w0.a(), this.w0.G5);
                    Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    bp3 bp3Var = new bp3(k);
                    zw1 zw1Var4 = this.w0;
                    bp3Var.H2 = zw1Var4;
                    zw1Var4.presentFragment(bp3Var);
                }
            }
        }
    }

    @Override // w4c
    public final boolean a() {
        zw1 zw1Var;
        zw1 zw1Var2 = this.w0;
        if ((zw1Var2 != null && zw1Var2.a() == 489000) || (zw1Var = this.w0) == null) {
            return true;
        }
        if (!gl3.B(zw1Var.a()) && this.w0.d8()) {
            return false;
        }
        r4c r4cVar = this.W;
        return r4cVar == null || ((bf2) r4cVar).getMessageObject() == null || ((bf2) this.W).getMessageObject().k == null || !((bf2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(zw1 zw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = zw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.A9.q0 == false) goto L42;
     */
    @Override // w4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        r4c r4cVar;
        zw1 zw1Var;
        TLRPC.Chat chat;
        zw1 zw1Var2 = this.w0;
        if (zw1Var2 == null || zw1Var2.a() != 489000) {
            zw1 zw1Var3 = this.w0;
            boolean z = (zw1Var3 != null && zw1Var3.d8()) || !((r4cVar = this.W) == null || ((bf2) r4cVar).getMessageObject() == null || ((bf2) this.W).getMessageObject().k == null || !((bf2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (zw1Var = this.w0) != null && zw1Var.h == null) {
                r4c r4cVar2 = this.W;
                if (r4cVar2 != null) {
                    if (((bf2) r4cVar2).getMessageObject() != null && ((bf2) this.W).getMessageObject().D != 23 && !((bf2) this.W).getMessageObject().Y4() && !((bf2) this.W).getMessageObject().E3() && (((bf2) this.W).getMessageObject().y2 == null || h1a.c(((bf2) this.W).getMessageObject()))) {
                        zw1Var = this.w0;
                    }
                }
                if (!zw1Var.getMessagesController().o4.B(this.w0.o6) && !muc.C(this.w0.o6) && (!z || (chat = this.w0.e) == null || dg2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w4c
    public final int n() {
        zw1 zw1Var = this.w0;
        if (zw1Var == null) {
            return 0;
        }
        return zw1Var.hb;
    }

    @Override // w4c
    public final int o() {
        zw1 zw1Var = this.w0;
        if (zw1Var == null) {
            return 0;
        }
        return (int) zw1Var.V9;
    }

    @Override // w4c
    public final f6c p() {
        zw1 zw1Var = this.w0;
        if (zw1Var != null) {
            return zw1Var.Ka;
        }
        return null;
    }

    @Override // w4c
    public final int s(int i) {
        return j6c.u0(i, this.w0.Ka);
    }
}
