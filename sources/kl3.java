// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kl3 implements tj5 {
    public final /* synthetic */ de a;
    public final /* synthetic */ om3 b;

    public kl3(om3 om3Var, de deVar) {
        this.b = om3Var;
        this.a = deVar;
    }

    @Override // tj5
    public final void a(uj5 uj5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {uj5Var, null};
        final byte b3 = 0;
        cqc cqcVar = new cqc(this) { // from class: il3
            public final /* synthetic */ kl3 b;

            {
                this.b = this;
            }

            @Override // cqc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                kl3 kl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        om3 om3Var = kl3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            pj1 pj1Var = new pj1(bundle);
                            pj1Var.u0 = new ka2(runnable, (byte) 18);
                            om3Var.presentFragment(pj1Var);
                            eVarArr2[1] = pj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        om3 om3Var2 = kl3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new uj3(kl3Var, eVarArr2, (byte) 3));
                        break;
                }
            }
        };
        final byte b4 = 1;
        cqc cqcVar2 = new cqc(this) { // from class: il3
            public final /* synthetic */ kl3 b;

            {
                this.b = this;
            }

            @Override // cqc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                kl3 kl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        om3 om3Var = kl3Var.b;
                        Boolean bool = om3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", om3Var.H.has_username.booleanValue());
                            pj1 pj1Var = new pj1(bundle);
                            pj1Var.u0 = new ka2(runnable, (byte) 18);
                            om3Var.presentFragment(pj1Var);
                            eVarArr2[1] = pj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        om3 om3Var2 = kl3Var.b;
                        om3Var2.n5(om3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new uj3(kl3Var, eVarArr2, (byte) 3));
                        break;
                }
            }
        };
        de deVar = this.a;
        Utilities.u(0, cqcVar, cqcVar2, new ohc((Object) this, (Object) deVar, j, (byte) 2), new cqc(this) { // from class: jl3
            public final /* synthetic */ kl3 b;

            {
                this.b = this;
            }

            @Override // cqc
            public final void a(Object obj) {
                byte b5 = b;
                kl3 kl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = kl3Var.b;
                        if (om3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User Z1 = om3Var.getMessagesController().Z1(Long.valueOf(om3Var.I));
                            pk7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.g5(j, Z1, tL_chatAdminRights, null, false, om3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = kl3Var.b;
                        if (om3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            pk7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().g5(j2, znc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new cqc(this) { // from class: jl3
            public final /* synthetic */ kl3 b;

            {
                this.b = this;
            }

            @Override // cqc
            public final void a(Object obj) {
                byte b5 = b2;
                kl3 kl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        om3 om3Var = kl3Var.b;
                        if (om3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User Z1 = om3Var.getMessagesController().Z1(Long.valueOf(om3Var.I));
                            pk7 messagesController = om3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = om3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.g5(j, Z1, tL_chatAdminRights, null, false, om3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        om3 om3Var2 = kl3Var.b;
                        if (om3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            pk7 messagesController2 = om3Var2.getMessagesController();
                            long j2 = j;
                            om3Var2.getMessagesController().g5(j2, znc.h(om3Var2.getAccountInstance().a).f(), xf2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, om3Var2.H.user_admin_rights), null, false, om3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new qhc((Object) this, (Object) deVar, j, (Object) eVarArr, (byte) 3));
    }
}
