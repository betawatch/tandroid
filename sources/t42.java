// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t42(mfb mfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = mfbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // qmc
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
                ((h52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                bf8 bf8Var = ((xd8) obj3).a;
                TLRPC.User user = bf8Var.E2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = bf8Var.E2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = bf8Var.k0.f;
                accountInstance = bf8Var.getAccountInstance();
                long j2 = j;
                nga.R(this.c, bf8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, bf8Var.p1.a, eVar, this.b);
                bf8Var.C1.setFieldText("");
                bf8Var.U(l.longValue() <= 0);
                my6.d0(bf8Var.d2).w0(j2, false);
                break;
            case 2:
                mfb mfbVar = (mfb) obj3;
                List list = (List) obj2;
                ofb ofbVar = mfbVar.q;
                TLObject c2 = ij7.s1(mfbVar.c).c2(mfbVar.D);
                mfbVar.G = false;
                if (c2 == null) {
                    mfbVar.J = 0;
                    mfbVar.H = "";
                    bm.r(ofbVar);
                    bm.f3(ofbVar);
                    break;
                } else {
                    mfbVar.q(i, list, z);
                    break;
                }
            default:
                final ric ricVar = (ric) obj2;
                final u71 u71Var = new u71(obj3, i, obj, (byte) 7);
                if (!z) {
                    sic sicVar = ricVar.i;
                    if (!ricVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = ricVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sicVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: pic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        ric ricVar2 = ricVar;
                                        ricVar2.getClass();
                                        bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ric ricVar3 = ricVar;
                                        ricVar3.getClass();
                                        bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ric ricVar4 = ricVar;
                                        ricVar4.getClass();
                                        bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = ij7.s1(sicVar.a).o1(ricVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(sicVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: pic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        ric ricVar2 = ricVar;
                                        ricVar2.getClass();
                                        bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ric ricVar3 = ricVar;
                                        ricVar3.getClass();
                                        bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ric ricVar4 = ricVar;
                                        ricVar4.getClass();
                                        bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    sic sicVar2 = ricVar.i;
                    if (!ricVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = ricVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(sicVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: pic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        ric ricVar2 = ricVar;
                                        ricVar2.getClass();
                                        bm.f3(new qic(ricVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ric ricVar3 = ricVar;
                                        ricVar3.getClass();
                                        bm.f3(new qic(ricVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ric ricVar4 = ricVar;
                                        ricVar4.getClass();
                                        bm.f3(new qic(ricVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ij7.s1(sicVar2.a).o1(ricVar.c);
                        ConnectionsManager.getInstance(sicVar2.a).sendRequestTyped(confirmbotconnection, new yg7(ricVar, u71Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ t42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ t42(boolean[] zArr, int i, boolean z, ric ricVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ricVar;
    }
}
