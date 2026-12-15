// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ll3 implements fj5 {
    public final /* synthetic */ de a;
    public final /* synthetic */ om3 b;

    public ll3(om3 om3Var, de deVar) {
        this.b = om3Var;
        this.a = deVar;
    }

    @Override // fj5
    public final void a(gj5 gj5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {gj5Var, null};
        final byte b3 = 0;
        xmc xmcVar = new xmc(this) { // from class: jl3
            public final /* synthetic */ ll3 b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ll3 ll3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        om3 om3Var = ll3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            om3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        om3 om3Var2 = ll3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vj3(ll3Var, eVarArr2, (byte) 3));
                        break;
                }
            }
        };
        final byte b4 = 1;
        xmc xmcVar2 = new xmc(this) { // from class: jl3
            public final /* synthetic */ ll3 b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ll3 ll3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        om3 om3Var = ll3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            sj1 sj1Var = new sj1(bundle);
                            sj1Var.u0 = new la2(runnable, (byte) 18);
                            om3Var.presentFragment(sj1Var);
                            eVarArr2[1] = sj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        om3 om3Var2 = ll3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new vj3(ll3Var, eVarArr2, (byte) 3));
                        break;
                }
            }
        };
        de deVar = this.a;
        Utilities.u(0, xmcVar, xmcVar2, new vec((Object) this, (Object) deVar, j, (byte) 2), new xmc(this) { // from class: kl3
            public final /* synthetic */ ll3 b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                byte b5 = b;
                ll3 ll3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = ll3Var.b;
                        if (om3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(om3Var.I));
                            lj7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, om3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = ll3Var.b;
                        if (om3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            lj7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().e5(j2, dlc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new xmc(this) { // from class: kl3
            public final /* synthetic */ ll3 b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                byte b5 = b2;
                ll3 ll3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = ll3Var.b;
                        if (om3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(om3Var.I));
                            lj7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, om3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = ll3Var.b;
                        if (om3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            lj7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().e5(j2, dlc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new xec((Object) this, (Object) deVar, j, (Object) eVarArr, (byte) 3));
    }
}
