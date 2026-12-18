// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ni7 implements gk9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ui7 b;

    public ni7(ui7 ui7Var, e eVar) {
        this.b = ui7Var;
        this.a = eVar;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        vk9 vk9Var2 = vk9Var;
        if (vk9Var2 != null) {
            ui7 ui7Var = this.b;
            mi7 mi7Var = ui7Var.h0;
            ki7 ki7Var = ui7Var.d0;
            int i = ui7Var.c;
            if (mi7Var != null) {
                boolean z5 = !ztc.h(i).p() && vk9Var2.d;
                bf2 bf2Var = ui7Var.T;
                if (bf2Var != null) {
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = vk9Var2.c;
                    b = 4;
                    int i2 = message.flags2;
                    if (j3 == j2) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        ui7Var.T.D3(messageObject, ui7Var.j(messageObject), ui7Var.Q.size() > 1, false, false, false);
                        ui7Var.h0.setSelectedReactionAnimated(z4 ? null : vk9Var2);
                        if (ui7Var.h0.getReactionsWindow() != null && ui7Var.h0.getReactionsWindow().m != null) {
                            y83 y83Var = ui7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                vk9Var2 = null;
                            }
                            y83Var.setSelectedReaction(vk9Var2);
                            ui7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ki7Var.c();
                    if (!z4) {
                        ki7Var.n(ui7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    li7 li7Var = ui7Var.a0;
                    if (li7Var != null) {
                        li7Var.setEffect(messageObject.k.effect);
                    }
                    ui7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (ui7Var.o0 != null) {
                        long j4 = vk9Var2.c;
                        if (j4 == ui7Var.L) {
                            ui7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            ui7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        li7 li7Var2 = ui7Var.a0;
                        if (li7Var2 != null) {
                            li7Var2.setEffect(j);
                        }
                        ui7Var.m(ui7Var.L);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = ui7Var.L == 0 ? null : ep7.s1(i).Z0(ui7Var.L);
                            pm pmVar = ui7Var.M;
                            if (pmVar != null) {
                                if (ui7Var.L == 0 || Z0 == null) {
                                    pmVar.g(null, true);
                                } else {
                                    pmVar.g(m14.g(Z0.emoticon), true);
                                }
                            }
                            ui7Var.h0.setSelectedReactionAnimated(z3 ? null : vk9Var2);
                            if (ui7Var.h0.getReactionsWindow() != null && ui7Var.h0.getReactionsWindow().m != null) {
                                y83 y83Var2 = ui7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    vk9Var2 = null;
                                }
                                y83Var2.setSelectedReaction(vk9Var2);
                                ui7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        ki7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = ui7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            ui7Var.d0.d(null, 0, null, new ug7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new d51(ui7Var.J, ui7Var.b).Q(R.raw.star_premium_2, 36, cm.Q2(on6.M0(2131754238, null), -1, 2, new sh0(eVar, b), null)).j();
                }
                ui7Var.K.invalidate();
            }
        }
    }

    @Override // gk9
    public final void O() {
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
