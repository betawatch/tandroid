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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t42(qfb qfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = qfbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // zmc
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
                ff8 ff8Var = ((be8) obj3).a;
                TLRPC.User user = ff8Var.E2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ff8Var.E2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = ff8Var.k0.f;
                accountInstance = ff8Var.getAccountInstance();
                long j2 = j;
                rga.R(this.c, ff8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ff8Var.p1.a, eVar, this.b);
                ff8Var.C1.setFieldText("");
                ff8Var.U(l.longValue() <= 0);
                qy6.d0(ff8Var.d2).w0(j2, false);
                break;
            case 2:
                qfb qfbVar = (qfb) obj3;
                List list = (List) obj2;
                sfb sfbVar = qfbVar.q;
                TLObject c2 = mj7.s1(qfbVar.c).c2(qfbVar.D);
                qfbVar.G = false;
                if (c2 == null) {
                    qfbVar.J = 0;
                    qfbVar.H = "";
                    bm.r(sfbVar);
                    bm.f3(sfbVar);
                    break;
                } else {
                    qfbVar.q(i, list, z);
                    break;
                }
            default:
                final ajc ajcVar = (ajc) obj2;
                final u71 u71Var = new u71(obj3, i, obj, (byte) 7);
                if (!z) {
                    bjc bjcVar = ajcVar.i;
                    if (!ajcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = ajcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bjcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: yic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        ajc ajcVar2 = ajcVar;
                                        ajcVar2.getClass();
                                        bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ajc ajcVar3 = ajcVar;
                                        ajcVar3.getClass();
                                        bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ajc ajcVar4 = ajcVar;
                                        ajcVar4.getClass();
                                        bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = mj7.s1(bjcVar.a).o1(ajcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(bjcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: yic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        ajc ajcVar2 = ajcVar;
                                        ajcVar2.getClass();
                                        bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ajc ajcVar3 = ajcVar;
                                        ajcVar3.getClass();
                                        bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ajc ajcVar4 = ajcVar;
                                        ajcVar4.getClass();
                                        bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    bjc bjcVar2 = ajcVar.i;
                    if (!ajcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = ajcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(bjcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: yic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        ajc ajcVar2 = ajcVar;
                                        ajcVar2.getClass();
                                        bm.f3(new zic(ajcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        ajc ajcVar3 = ajcVar;
                                        ajcVar3.getClass();
                                        bm.f3(new zic(ajcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ajc ajcVar4 = ajcVar;
                                        ajcVar4.getClass();
                                        bm.f3(new zic(ajcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = mj7.s1(bjcVar2.a).o1(ajcVar.c);
                        ConnectionsManager.getInstance(bjcVar2.a).sendRequestTyped(confirmbotconnection, new ch7(ajcVar, u71Var, (byte) 17));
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

    public /* synthetic */ t42(boolean[] zArr, int i, boolean z, ajc ajcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ajcVar;
    }
}
