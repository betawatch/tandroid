// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cj3 implements ye5 {
    public final /* synthetic */ id a;
    public final /* synthetic */ gk3 b;

    public cj3(gk3 gk3Var, id idVar) {
        this.b = gk3Var;
        this.a = idVar;
    }

    @Override // ye5
    public final void a(ze5 ze5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {ze5Var, null};
        final byte b3 = 0;
        ngc ngcVar = new ngc(this) { // from class: aj3
            public final /* synthetic */ cj3 b;

            {
                this.b = this;
            }

            @Override // ngc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                cj3 cj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        gk3 gk3Var = cj3Var.b;
                        Boolean bool = gk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", gk3Var.H.has_username.booleanValue());
                            ii1 ii1Var = new ii1(bundle);
                            ii1Var.v0 = new u82(runnable, (byte) 18);
                            gk3Var.presentFragment(ii1Var);
                            eVarArr2[1] = ii1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        gk3 gk3Var2 = cj3Var.b;
                        gk3Var2.l5(gk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ie3(cj3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        final byte b4 = 1;
        ngc ngcVar2 = new ngc(this) { // from class: aj3
            public final /* synthetic */ cj3 b;

            {
                this.b = this;
            }

            @Override // ngc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                cj3 cj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        gk3 gk3Var = cj3Var.b;
                        Boolean bool = gk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", gk3Var.H.has_username.booleanValue());
                            ii1 ii1Var = new ii1(bundle);
                            ii1Var.v0 = new u82(runnable, (byte) 18);
                            gk3Var.presentFragment(ii1Var);
                            eVarArr2[1] = ii1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        gk3 gk3Var2 = cj3Var.b;
                        gk3Var2.l5(gk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new ie3(cj3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        id idVar = this.a;
        Utilities.u(0, ngcVar, ngcVar2, new n8c((Object) this, (Object) idVar, j, (byte) 2), new ngc(this) { // from class: bj3
            public final /* synthetic */ cj3 b;

            {
                this.b = this;
            }

            @Override // ngc
            public final void a(Object obj) {
                byte b5 = b;
                cj3 cj3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        gk3 gk3Var = cj3Var.b;
                        if (gk3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.I));
                            ef7 messagesController = gk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = gk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, gk3Var, bool == null || !bool.booleanValue(), true, null, runnable, new td(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        gk3 gk3Var2 = cj3Var.b;
                        if (gk3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            ef7 messagesController2 = gk3Var2.getMessagesController();
                            long j2 = j;
                            gk3Var2.getMessagesController().d5(j2, wec.h(gk3Var2.getAccountInstance().a).f(), zd2.o0(messagesController2.M0(Long.valueOf(j2)).admin_rights, gk3Var2.H.user_admin_rights), null, false, gk3Var2, false, true, null, runnable2, new td(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new ngc(this) { // from class: bj3
            public final /* synthetic */ cj3 b;

            {
                this.b = this;
            }

            @Override // ngc
            public final void a(Object obj) {
                byte b5 = b2;
                cj3 cj3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        gk3 gk3Var = cj3Var.b;
                        if (gk3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.I));
                            ef7 messagesController = gk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = gk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, gk3Var, bool == null || !bool.booleanValue(), true, null, runnable, new td(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        gk3 gk3Var2 = cj3Var.b;
                        if (gk3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            ef7 messagesController2 = gk3Var2.getMessagesController();
                            long j2 = j;
                            gk3Var2.getMessagesController().d5(j2, wec.h(gk3Var2.getAccountInstance().a).f(), zd2.o0(messagesController2.M0(Long.valueOf(j2)).admin_rights, gk3Var2.H.user_admin_rights), null, false, gk3Var2, false, true, null, runnable2, new td(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new p8c((Object) this, (Object) idVar, j, (Object) eVarArr, (byte) 3));
    }
}
