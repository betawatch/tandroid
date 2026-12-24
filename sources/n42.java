// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_changeAuthorizationSettings;
import org.telegram.tlgen.TLMethod_account_confirmBotConnection;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n42(mhb mhbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = mhbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // cqc
    public final void a(Object obj) {
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((b52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                vg8 vg8Var = ((sf8) obj3).a;
                TLRPC.User user = vg8Var.E2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = vg8Var.E2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = vg8Var.k0.f;
                accountInstance = vg8Var.getAccountInstance();
                long j2 = j;
                pia.R(this.c, vg8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, vg8Var.p1.a, eVar, this.b);
                vg8Var.C1.setFieldText("");
                vg8Var.U(l.longValue() <= 0);
                uz6.e0(vg8Var.d2).x0(j2, false);
                break;
            case 2:
                mhb mhbVar = (mhb) obj3;
                List list = (List) obj2;
                ohb ohbVar = mhbVar.q;
                TLObject e2 = pk7.u1(mhbVar.c).e2(mhbVar.D);
                mhbVar.G = false;
                if (e2 == null) {
                    mhbVar.J = 0;
                    mhbVar.H = "";
                    bm.r(ohbVar);
                    bm.g3(ohbVar);
                    break;
                } else {
                    mhbVar.q(i, list, z);
                    break;
                }
            default:
                final qlc qlcVar = (qlc) obj2;
                final r71 r71Var = new r71(obj3, i, obj, (byte) 8);
                if (!z) {
                    rlc rlcVar = qlcVar.i;
                    if (!qlcVar.a) {
                        TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                        tLMethod_account_resetAuthorization.hash = qlcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rlcVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(tLMethod_account_resetAuthorization, new RequestDelegate() { // from class: olc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        qlc qlcVar2 = qlcVar;
                                        qlcVar2.getClass();
                                        bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        qlc qlcVar3 = qlcVar;
                                        qlcVar3.getClass();
                                        bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qlc qlcVar4 = qlcVar;
                                        qlcVar4.getClass();
                                        bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                        tLMethod_account_updateConnectedBot.deleted = true;
                        tLMethod_account_updateConnectedBot.bot = pk7.u1(rlcVar.a).q1(qlcVar.c);
                        tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(rlcVar.a).sendRequest(tLMethod_account_updateConnectedBot, new RequestDelegate() { // from class: olc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        qlc qlcVar2 = qlcVar;
                                        qlcVar2.getClass();
                                        bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        qlc qlcVar3 = qlcVar;
                                        qlcVar3.getClass();
                                        bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qlc qlcVar4 = qlcVar;
                                        qlcVar4.getClass();
                                        bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    rlc rlcVar2 = qlcVar.i;
                    if (!qlcVar.a) {
                        TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
                        tLMethod_account_changeAuthorizationSettings.hash = qlcVar.b;
                        tLMethod_account_changeAuthorizationSettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(rlcVar2.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new RequestDelegate() { // from class: olc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        qlc qlcVar2 = qlcVar;
                                        qlcVar2.getClass();
                                        bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        qlc qlcVar3 = qlcVar;
                                        qlcVar3.getClass();
                                        bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qlc qlcVar4 = qlcVar;
                                        qlcVar4.getClass();
                                        bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_confirmBotConnection tLMethod_account_confirmBotConnection = new TLMethod_account_confirmBotConnection();
                        tLMethod_account_confirmBotConnection.bot_id = pk7.u1(rlcVar2.a).q1(qlcVar.c);
                        ConnectionsManager.getInstance(rlcVar2.a).sendRequestTyped(tLMethod_account_confirmBotConnection, new ji7(qlcVar, r71Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ n42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ n42(boolean[] zArr, int i, boolean z, qlc qlcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = qlcVar;
    }
}
