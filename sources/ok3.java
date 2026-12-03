// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ok3 implements rg5 {
    public final /* synthetic */ pd a;
    public final /* synthetic */ rl3 b;

    public ok3(rl3 rl3Var, pd pdVar) {
        this.b = rl3Var;
        this.a = pdVar;
    }

    @Override // rg5
    public final void a(sg5 sg5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {sg5Var, null};
        final byte b3 = 0;
        qic qicVar = new qic(this) { // from class: mk3
            public final /* synthetic */ ok3 b;

            {
                this.b = this;
            }

            @Override // qic
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ok3 ok3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        rl3 rl3Var = ok3Var.b;
                        Boolean bool = rl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", rl3Var.H.has_username.booleanValue());
                            hj1 hj1Var = new hj1(bundle);
                            hj1Var.v0 = new ba2(runnable, (byte) 18);
                            rl3Var.presentFragment(hj1Var);
                            eVarArr2[1] = hj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        rl3 rl3Var2 = ok3Var.b;
                        rl3Var2.m5(rl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ui3(ok3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        final byte b4 = 1;
        qic qicVar2 = new qic(this) { // from class: mk3
            public final /* synthetic */ ok3 b;

            {
                this.b = this;
            }

            @Override // qic
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                ok3 ok3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        rl3 rl3Var = ok3Var.b;
                        Boolean bool = rl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", rl3Var.H.has_username.booleanValue());
                            hj1 hj1Var = new hj1(bundle);
                            hj1Var.v0 = new ba2(runnable, (byte) 18);
                            rl3Var.presentFragment(hj1Var);
                            eVarArr2[1] = hj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        rl3 rl3Var2 = ok3Var.b;
                        rl3Var2.m5(rl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ui3(ok3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        pd pdVar = this.a;
        Utilities.u(0, qicVar, qicVar2, new oac((Object) this, (Object) pdVar, j, (byte) 2), new qic(this) { // from class: nk3
            public final /* synthetic */ ok3 b;

            {
                this.b = this;
            }

            @Override // qic
            public final void a(Object obj) {
                byte b5 = b;
                ok3 ok3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        rl3 rl3Var = ok3Var.b;
                        if (rl3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I));
                            zg7 messagesController = rl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = rl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.c5(j, X1, tL_chatAdminRights, null, false, rl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new ae(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        rl3 rl3Var2 = ok3Var.b;
                        if (rl3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            zg7 messagesController2 = rl3Var2.getMessagesController();
                            long j2 = j;
                            rl3Var2.getMessagesController().c5(j2, ygc.h(rl3Var2.getAccountInstance().a).f(), gf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, rl3Var2.H.user_admin_rights), null, false, rl3Var2, false, true, null, runnable2, new ae(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new qic(this) { // from class: nk3
            public final /* synthetic */ ok3 b;

            {
                this.b = this;
            }

            @Override // qic
            public final void a(Object obj) {
                byte b5 = b2;
                ok3 ok3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        rl3 rl3Var = ok3Var.b;
                        if (rl3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I));
                            zg7 messagesController = rl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = rl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.c5(j, X1, tL_chatAdminRights, null, false, rl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new ae(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        rl3 rl3Var2 = ok3Var.b;
                        if (rl3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            zg7 messagesController2 = rl3Var2.getMessagesController();
                            long j2 = j;
                            rl3Var2.getMessagesController().c5(j2, ygc.h(rl3Var2.getAccountInstance().a).f(), gf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, rl3Var2.H.user_admin_rights), null, false, rl3Var2, false, true, null, runnable2, new ae(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new qac((Object) this, (Object) pdVar, j, (Object) eVarArr, (byte) 3));
    }
}
