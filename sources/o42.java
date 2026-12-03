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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o42(kbb kbbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = kbbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // pic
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
                ((c52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                nb8 nb8Var = ((ia8) obj3).a;
                TLRPC.User user = nb8Var.X2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = nb8Var.X2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = nb8Var.D0.f;
                accountInstance = nb8Var.getAccountInstance();
                long j2 = j;
                cda.R(this.c, nb8Var.v1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, nb8Var.I1.a, eVar, this.b);
                nb8Var.V1.setFieldText("");
                nb8Var.c0(l.longValue() <= 0);
                gw6.d0(nb8Var.w2).w0(j2, false);
                break;
            case 2:
                kbb kbbVar = (kbb) obj3;
                List list = (List) obj2;
                mbb mbbVar = kbbVar.q;
                TLObject c2 = yg7.s1(kbbVar.c).c2(kbbVar.D);
                kbbVar.G = false;
                if (c2 == null) {
                    kbbVar.J = 0;
                    kbbVar.H = "";
                    ol.r(mbbVar);
                    ol.d3(mbbVar);
                    break;
                } else {
                    kbbVar.q(i, list, z);
                    break;
                }
            default:
                final tec tecVar = (tec) obj2;
                final g71 g71Var = new g71(obj3, i, obj, (byte) 8);
                if (!z) {
                    uec uecVar = tecVar.i;
                    if (!tecVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = tecVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uecVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: rec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        tec tecVar2 = tecVar;
                                        tecVar2.getClass();
                                        ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                        break;
                                    case 1:
                                        tec tecVar3 = tecVar;
                                        tecVar3.getClass();
                                        ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        tec tecVar4 = tecVar;
                                        tecVar4.getClass();
                                        ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = yg7.s1(uecVar.a).o1(tecVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(uecVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: rec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        tec tecVar2 = tecVar;
                                        tecVar2.getClass();
                                        ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                        break;
                                    case 1:
                                        tec tecVar3 = tecVar;
                                        tecVar3.getClass();
                                        ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        tec tecVar4 = tecVar;
                                        tecVar4.getClass();
                                        ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    uec uecVar2 = tecVar.i;
                    if (!tecVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = tecVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(uecVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: rec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        tec tecVar2 = tecVar;
                                        tecVar2.getClass();
                                        ol.d3(new sec(tecVar2, tLObject, g71Var, tL_error));
                                        break;
                                    case 1:
                                        tec tecVar3 = tecVar;
                                        tecVar3.getClass();
                                        ol.d3(new sec(tecVar3, g71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        tec tecVar4 = tecVar;
                                        tecVar4.getClass();
                                        ol.d3(new sec(tecVar4, g71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = yg7.s1(uecVar2.a).o1(tecVar.c);
                        ConnectionsManager.getInstance(uecVar2.a).sendRequestTyped(confirmbotconnection, new le7(tecVar, g71Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ o42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ o42(boolean[] zArr, int i, boolean z, tec tecVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = tecVar;
    }
}
