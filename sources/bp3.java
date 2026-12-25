// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bp3 implements ep5 {
    public final /* synthetic */ ef a;
    public final /* synthetic */ eq3 b;

    public bp3(eq3 eq3Var, ef efVar) {
        this.b = eq3Var;
        this.a = efVar;
    }

    @Override // ep5
    public final void a(fp5 fp5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {fp5Var, null};
        final byte b3 = 0;
        cxc cxcVar = new cxc(this) { // from class: zo3
            public final /* synthetic */ bp3 b;

            {
                this.b = this;
            }

            @Override // cxc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                bp3 bp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        eq3 eq3Var = bp3Var.b;
                        Boolean bool = eq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", eq3Var.K.has_username.booleanValue());
                            jl1 jl1Var = new jl1(bundle);
                            jl1Var.x0 = new nc2(runnable, (byte) 18);
                            eq3Var.presentFragment(jl1Var);
                            eVarArr2[1] = jl1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        eq3 eq3Var2 = bp3Var.b;
                        eq3Var2.u5(eq3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new bk3(bp3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        cxc cxcVar2 = new cxc(this) { // from class: zo3
            public final /* synthetic */ bp3 b;

            {
                this.b = this;
            }

            @Override // cxc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                bp3 bp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        eq3 eq3Var = bp3Var.b;
                        Boolean bool = eq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", eq3Var.K.has_username.booleanValue());
                            jl1 jl1Var = new jl1(bundle);
                            jl1Var.x0 = new nc2(runnable, (byte) 18);
                            eq3Var.presentFragment(jl1Var);
                            eVarArr2[1] = jl1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        eq3 eq3Var2 = bp3Var.b;
                        eq3Var2.u5(eq3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new bk3(bp3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        ef efVar = this.a;
        Utilities.u(0, cxcVar, cxcVar2, new moc((Object) this, (Object) efVar, j, (byte) 2), new cxc(this) { // from class: ap3
            public final /* synthetic */ bp3 b;

            {
                this.b = this;
            }

            @Override // cxc
            public final void a(Object obj) {
                byte b5 = b;
                bp3 bp3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        eq3 eq3Var = bp3Var.b;
                        if (eq3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L));
                            cq7 messagesController = eq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = eq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.j5(j, b22, tL_chatAdminRights, null, false, eq3Var, bool == null || !bool.booleanValue(), true, null, runnable, new qf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        eq3 eq3Var2 = bp3Var.b;
                        if (eq3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            cq7 messagesController2 = eq3Var2.getMessagesController();
                            long j2 = j;
                            eq3Var2.getMessagesController().j5(j2, yuc.h(eq3Var2.getAccountInstance().a).f(), bi2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, eq3Var2.K.user_admin_rights), null, false, eq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new cxc(this) { // from class: ap3
            public final /* synthetic */ bp3 b;

            {
                this.b = this;
            }

            @Override // cxc
            public final void a(Object obj) {
                byte b5 = b2;
                bp3 bp3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        eq3 eq3Var = bp3Var.b;
                        if (eq3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L));
                            cq7 messagesController = eq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = eq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.j5(j, b22, tL_chatAdminRights, null, false, eq3Var, bool == null || !bool.booleanValue(), true, null, runnable, new qf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        eq3 eq3Var2 = bp3Var.b;
                        if (eq3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            cq7 messagesController2 = eq3Var2.getMessagesController();
                            long j2 = j;
                            eq3Var2.getMessagesController().j5(j2, yuc.h(eq3Var2.getAccountInstance().a).f(), bi2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, eq3Var2.K.user_admin_rights), null, false, eq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new ooc((Object) this, (Object) efVar, j, (Object) eVarArr, (byte) 3));
    }
}
