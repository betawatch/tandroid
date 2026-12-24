// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dp3 implements ip5 {
    public final /* synthetic */ ef a;
    public final /* synthetic */ gq3 b;

    public dp3(gq3 gq3Var, ef efVar) {
        this.b = gq3Var;
        this.a = efVar;
    }

    @Override // ip5
    public final void a(jp5 jp5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {jp5Var, null};
        final byte b3 = 0;
        kyc kycVar = new kyc(this) { // from class: bp3
            public final /* synthetic */ dp3 b;

            {
                this.b = this;
            }

            @Override // kyc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                dp3 dp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        gq3 gq3Var = dp3Var.b;
                        Boolean bool = gq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", gq3Var.K.has_username.booleanValue());
                            ll1 ll1Var = new ll1(bundle);
                            ll1Var.x0 = new pc2(runnable, (byte) 18);
                            gq3Var.presentFragment(ll1Var);
                            eVarArr2[1] = ll1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        gq3 gq3Var2 = dp3Var.b;
                        gq3Var2.u5(gq3Var2.getMessagesController().N0(Long.valueOf(j2)), runnable, new dk3(dp3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        kyc kycVar2 = new kyc(this) { // from class: bp3
            public final /* synthetic */ dp3 b;

            {
                this.b = this;
            }

            @Override // kyc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                dp3 dp3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        gq3 gq3Var = dp3Var.b;
                        Boolean bool = gq3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", gq3Var.K.has_username.booleanValue());
                            ll1 ll1Var = new ll1(bundle);
                            ll1Var.x0 = new pc2(runnable, (byte) 18);
                            gq3Var.presentFragment(ll1Var);
                            eVarArr2[1] = ll1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        gq3 gq3Var2 = dp3Var.b;
                        gq3Var2.u5(gq3Var2.getMessagesController().N0(Long.valueOf(j2)), runnable, new dk3(dp3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        ef efVar = this.a;
        Utilities.u(0, kycVar, kycVar2, new vpc((Object) this, (Object) efVar, j, (byte) 2), new kyc(this) { // from class: cp3
            public final /* synthetic */ dp3 b;

            {
                this.b = this;
            }

            @Override // kyc
            public final void a(Object obj) {
                byte b5 = b;
                dp3 dp3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        gq3 gq3Var = dp3Var.b;
                        if (gq3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L));
                            pq7 messagesController = gq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = gq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, a2, tL_chatAdminRights, null, false, gq3Var, bool == null || !bool.booleanValue(), true, null, runnable, new qf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        gq3 gq3Var2 = dp3Var.b;
                        if (gq3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            pq7 messagesController2 = gq3Var2.getMessagesController();
                            long j2 = j;
                            gq3Var2.getMessagesController().i5(j2, hwc.h(gq3Var2.getAccountInstance().a).f(), di2.x0(messagesController2.N0(Long.valueOf(j2)).admin_rights, gq3Var2.K.user_admin_rights), null, false, gq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new kyc(this) { // from class: cp3
            public final /* synthetic */ dp3 b;

            {
                this.b = this;
            }

            @Override // kyc
            public final void a(Object obj) {
                byte b5 = b2;
                dp3 dp3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        gq3 gq3Var = dp3Var.b;
                        if (gq3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L));
                            pq7 messagesController = gq3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = gq3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, a2, tL_chatAdminRights, null, false, gq3Var, bool == null || !bool.booleanValue(), true, null, runnable, new qf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        gq3 gq3Var2 = dp3Var.b;
                        if (gq3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            pq7 messagesController2 = gq3Var2.getMessagesController();
                            long j2 = j;
                            gq3Var2.getMessagesController().i5(j2, hwc.h(gq3Var2.getAccountInstance().a).f(), di2.x0(messagesController2.N0(Long.valueOf(j2)).admin_rights, gq3Var2.K.user_admin_rights), null, false, gq3Var2, false, true, null, runnable2, new qf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new xpc((Object) this, (Object) efVar, j, (Object) eVarArr, (byte) 3));
    }
}
