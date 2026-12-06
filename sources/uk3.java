// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uk3 implements fh5 {
    public final /* synthetic */ wd a;
    public final /* synthetic */ xl3 b;

    public uk3(xl3 xl3Var, wd wdVar) {
        this.b = xl3Var;
        this.a = wdVar;
    }

    @Override // fh5
    public final void a(gh5 gh5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {gh5Var, null};
        final byte b3 = 0;
        mkc mkcVar = new mkc(this) { // from class: sk3
            public final /* synthetic */ uk3 b;

            {
                this.b = this;
            }

            @Override // mkc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                uk3 uk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        xl3 xl3Var = uk3Var.b;
                        Boolean bool = xl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", xl3Var.H.has_username.booleanValue());
                            nj1 nj1Var = new nj1(bundle);
                            nj1Var.v0 = new ga2(runnable, (byte) 18);
                            xl3Var.presentFragment(nj1Var);
                            eVarArr2[1] = nj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        xl3 xl3Var2 = uk3Var.b;
                        xl3Var2.m5(xl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new aj3(uk3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        final byte b4 = 1;
        mkc mkcVar2 = new mkc(this) { // from class: sk3
            public final /* synthetic */ uk3 b;

            {
                this.b = this;
            }

            @Override // mkc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                uk3 uk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        xl3 xl3Var = uk3Var.b;
                        Boolean bool = xl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", xl3Var.H.has_username.booleanValue());
                            nj1 nj1Var = new nj1(bundle);
                            nj1Var.v0 = new ga2(runnable, (byte) 18);
                            xl3Var.presentFragment(nj1Var);
                            eVarArr2[1] = nj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        xl3 xl3Var2 = uk3Var.b;
                        xl3Var2.m5(xl3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new aj3(uk3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        wd wdVar = this.a;
        Utilities.u(0, mkcVar, mkcVar2, new hcc((Object) this, (Object) wdVar, j, (byte) 2), new mkc(this) { // from class: tk3
            public final /* synthetic */ uk3 b;

            {
                this.b = this;
            }

            @Override // mkc
            public final void a(Object obj) {
                byte b5 = b;
                uk3 uk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        xl3 xl3Var = uk3Var.b;
                        if (xl3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I));
                            qh7 messagesController = xl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = xl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, xl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new he(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        xl3 xl3Var2 = uk3Var.b;
                        if (xl3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            qh7 messagesController2 = xl3Var2.getMessagesController();
                            long j2 = j;
                            xl3Var2.getMessagesController().e5(j2, uic.h(xl3Var2.getAccountInstance().a).f(), lf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, xl3Var2.H.user_admin_rights), null, false, xl3Var2, false, true, null, runnable2, new he(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new mkc(this) { // from class: tk3
            public final /* synthetic */ uk3 b;

            {
                this.b = this;
            }

            @Override // mkc
            public final void a(Object obj) {
                byte b5 = b2;
                uk3 uk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        xl3 xl3Var = uk3Var.b;
                        if (xl3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I));
                            qh7 messagesController = xl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = xl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, xl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new he(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        xl3 xl3Var2 = uk3Var.b;
                        if (xl3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            qh7 messagesController2 = xl3Var2.getMessagesController();
                            long j2 = j;
                            xl3Var2.getMessagesController().e5(j2, uic.h(xl3Var2.getAccountInstance().a).f(), lf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, xl3Var2.H.user_admin_rights), null, false, xl3Var2, false, true, null, runnable2, new he(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new jcc((Object) this, (Object) wdVar, j, (Object) eVarArr, (byte) 3));
    }
}
