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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t42(pfb pfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = pfbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // xmc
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
                ef8 ef8Var = ((ae8) obj3).a;
                TLRPC.User user = ef8Var.E2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ef8Var.E2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = ef8Var.k0.f;
                accountInstance = ef8Var.getAccountInstance();
                long j2 = j;
                qga.R(this.c, ef8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ef8Var.p1.a, eVar, this.b);
                ef8Var.C1.setFieldText("");
                ef8Var.U(l.longValue() <= 0);
                py6.d0(ef8Var.d2).w0(j2, false);
                break;
            case 2:
                pfb pfbVar = (pfb) obj3;
                List list = (List) obj2;
                rfb rfbVar = pfbVar.q;
                TLObject c2 = lj7.s1(pfbVar.c).c2(pfbVar.D);
                pfbVar.G = false;
                if (c2 == null) {
                    pfbVar.J = 0;
                    pfbVar.H = "";
                    bm.r(rfbVar);
                    bm.f3(rfbVar);
                    break;
                } else {
                    pfbVar.q(i, list, z);
                    break;
                }
            default:
                final yic yicVar = (yic) obj2;
                final u71 u71Var = new u71(obj3, i, obj, (byte) 7);
                if (!z) {
                    zic zicVar = yicVar.i;
                    if (!yicVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = yicVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zicVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: wic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        yic yicVar2 = yicVar;
                                        yicVar2.getClass();
                                        bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        yic yicVar3 = yicVar;
                                        yicVar3.getClass();
                                        bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        yic yicVar4 = yicVar;
                                        yicVar4.getClass();
                                        bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = lj7.s1(zicVar.a).o1(yicVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(zicVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: wic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        yic yicVar2 = yicVar;
                                        yicVar2.getClass();
                                        bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        yic yicVar3 = yicVar;
                                        yicVar3.getClass();
                                        bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        yic yicVar4 = yicVar;
                                        yicVar4.getClass();
                                        bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    zic zicVar2 = yicVar.i;
                    if (!yicVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = yicVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(zicVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: wic
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        yic yicVar2 = yicVar;
                                        yicVar2.getClass();
                                        bm.f3(new xic(yicVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        yic yicVar3 = yicVar;
                                        yicVar3.getClass();
                                        bm.f3(new xic(yicVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        yic yicVar4 = yicVar;
                                        yicVar4.getClass();
                                        bm.f3(new xic(yicVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = lj7.s1(zicVar2.a).o1(yicVar.c);
                        ConnectionsManager.getInstance(zicVar2.a).sendRequestTyped(confirmbotconnection, new bh7(yicVar, u71Var, (byte) 17));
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

    public /* synthetic */ t42(boolean[] zArr, int i, boolean z, yic yicVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = yicVar;
    }
}
