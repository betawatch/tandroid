// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ou1 extends dpb {
    public zv1 w0;

    @Override // opb
    public final void H(int i, int i2, s67 s67Var) {
        a aVar;
        a aVar2;
        n67 T6;
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            int min = Math.min(i2, zv1Var.getMessagesController().m4.V1.f() + i);
            if (s67Var.c1() != 0 && (T6 = this.w0.T6(s67Var.c1())) != null && !T6.i) {
                s67Var = T6.h;
            }
            if (s67Var != null) {
                ov1 b = ov1.b(i, min, s67Var);
                if (b.i != null) {
                    ns1 ns1Var = this.w0.a0;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.z()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.fc(s67Var, b);
                        ns1 ns1Var2 = this.w0.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.q1();
                            return;
                        }
                        return;
                    }
                    zv1 zv1Var2 = this.w0;
                    zv1Var2.D5 = b;
                    zv1Var2.F5 = s67Var;
                    zv1Var2.x5 = new w67(zv1Var2.h != null, zv1Var2.a8(), de2.p0(this.w0.e));
                    zv1 zv1Var3 = this.w0;
                    zv1Var3.x5.f(zv1Var3.F5, zv1Var3.T6(s67Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    bl3 bl3Var = new bl3(j);
                    zv1 zv1Var4 = this.w0;
                    bl3Var.E2 = zv1Var4;
                    zv1Var4.presentFragment(bl3Var);
                }
            }
        }
    }

    @Override // opb
    public final boolean a() {
        zv1 zv1Var;
        zv1 zv1Var2 = this.w0;
        if ((zv1Var2 != null && zv1Var2.a() == 489000) || (zv1Var = this.w0) == null) {
            return true;
        }
        if (!fh3.B(zv1Var.a()) && this.w0.a8()) {
            return false;
        }
        jpb jpbVar = this.W;
        return jpbVar == null || ((bd2) jpbVar).getMessageObject() == null || ((bd2) this.W).getMessageObject().k == null || !((bd2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(zv1 zv1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = zv1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.v9.q0 == false) goto L42;
     */
    @Override // opb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        jpb jpbVar;
        zv1 zv1Var;
        TLRPC.Chat chat;
        zv1 zv1Var2 = this.w0;
        if (zv1Var2 == null || zv1Var2.a() != 489000) {
            zv1 zv1Var3 = this.w0;
            boolean z = (zv1Var3 != null && zv1Var3.a8()) || !((jpbVar = this.W) == null || ((bd2) jpbVar).getMessageObject() == null || ((bd2) this.W).getMessageObject().k == null || !((bd2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (zv1Var = this.w0) != null && zv1Var.h == null) {
                jpb jpbVar2 = this.W;
                if (jpbVar2 != null) {
                    if (((bd2) jpbVar2).getMessageObject() != null && ((bd2) this.W).getMessageObject().D != 23 && !((bd2) this.W).getMessageObject().S4() && !((bd2) this.W).getMessageObject().z3() && (((bd2) this.W).getMessageObject().y2 == null || do9.c(((bd2) this.W).getMessageObject()))) {
                        zv1Var = this.w0;
                    }
                }
                if (!zv1Var.getMessagesController().j4.A(this.w0.l6) && !nec.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || de2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // opb
    public final int n() {
        zv1 zv1Var = this.w0;
        if (zv1Var == null) {
            return 0;
        }
        return zv1Var.Za;
    }

    @Override // opb
    public final int o() {
        zv1 zv1Var = this.w0;
        if (zv1Var == null) {
            return 0;
        }
        return (int) zv1Var.Q9;
    }

    @Override // opb
    public final wqb p() {
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            return zv1Var.Ca;
        }
        return null;
    }

    @Override // opb
    public final int s(int i) {
        return brb.v0(i, this.w0.Ca);
    }
}
