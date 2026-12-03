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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p42 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p42(lbb lbbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = lbbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // qic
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
                ((d52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ob8 ob8Var = ((ja8) obj3).a;
                TLRPC.User user = ob8Var.X2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ob8Var.X2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = ob8Var.D0.f;
                accountInstance = ob8Var.getAccountInstance();
                long j2 = j;
                dda.R(this.c, ob8Var.v1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ob8Var.I1.a, eVar, this.b);
                ob8Var.V1.setFieldText("");
                ob8Var.c0(l.longValue() <= 0);
                iw6.d0(ob8Var.w2).w0(j2, false);
                break;
            case 2:
                lbb lbbVar = (lbb) obj3;
                List list = (List) obj2;
                nbb nbbVar = lbbVar.q;
                TLObject c2 = ah7.s1(lbbVar.c).c2(lbbVar.D);
                lbbVar.G = false;
                if (c2 == null) {
                    lbbVar.J = 0;
                    lbbVar.H = "";
                    pl.r(nbbVar);
                    pl.e3(nbbVar);
                    break;
                } else {
                    lbbVar.q(i, list, z);
                    break;
                }
            default:
                final uec uecVar = (uec) obj2;
                final h71 h71Var = new h71(obj3, i, obj, (byte) 8);
                if (!z) {
                    vec vecVar = uecVar.i;
                    if (!uecVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = uecVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(vecVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: sec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        uec uecVar2 = uecVar;
                                        uecVar2.getClass();
                                        pl.e3(new tec(uecVar2, tLObject, h71Var, tL_error));
                                        break;
                                    case 1:
                                        uec uecVar3 = uecVar;
                                        uecVar3.getClass();
                                        pl.e3(new tec(uecVar3, h71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        uec uecVar4 = uecVar;
                                        uecVar4.getClass();
                                        pl.e3(new tec(uecVar4, h71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = ah7.s1(vecVar.a).o1(uecVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(vecVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: sec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        uec uecVar2 = uecVar;
                                        uecVar2.getClass();
                                        pl.e3(new tec(uecVar2, tLObject, h71Var, tL_error));
                                        break;
                                    case 1:
                                        uec uecVar3 = uecVar;
                                        uecVar3.getClass();
                                        pl.e3(new tec(uecVar3, h71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        uec uecVar4 = uecVar;
                                        uecVar4.getClass();
                                        pl.e3(new tec(uecVar4, h71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    vec vecVar2 = uecVar.i;
                    if (!uecVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = uecVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(vecVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: sec
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        uec uecVar2 = uecVar;
                                        uecVar2.getClass();
                                        pl.e3(new tec(uecVar2, tLObject, h71Var, tL_error));
                                        break;
                                    case 1:
                                        uec uecVar3 = uecVar;
                                        uecVar3.getClass();
                                        pl.e3(new tec(uecVar3, h71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        uec uecVar4 = uecVar;
                                        uecVar4.getClass();
                                        pl.e3(new tec(uecVar4, h71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ah7.s1(vecVar2.a).o1(uecVar.c);
                        ConnectionsManager.getInstance(vecVar2.a).sendRequestTyped(confirmbotconnection, new ne7(uecVar, h71Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ p42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ p42(boolean[] zArr, int i, boolean z, uec uecVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = uecVar;
    }
}
