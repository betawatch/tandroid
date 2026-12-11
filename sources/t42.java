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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t42(aeb aebVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = aebVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // xkc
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
                zd8 zd8Var = ((vc8) obj3).a;
                TLRPC.User user = zd8Var.D2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = zd8Var.D2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = zd8Var.j0.f;
                accountInstance = zd8Var.getAccountInstance();
                long j2 = j;
                ifa.R(this.c, zd8Var.b1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, zd8Var.o1.a, eVar, this.b);
                zd8Var.B1.setFieldText("");
                zd8Var.U(l.longValue() <= 0);
                rx6.d0(zd8Var.c2).w0(j2, false);
                break;
            case 2:
                aeb aebVar = (aeb) obj3;
                List list = (List) obj2;
                ceb cebVar = aebVar.q;
                TLObject c2 = li7.s1(aebVar.c).c2(aebVar.D);
                aebVar.G = false;
                if (c2 == null) {
                    aebVar.J = 0;
                    aebVar.H = "";
                    am.r(cebVar);
                    am.f3(cebVar);
                    break;
                } else {
                    aebVar.q(i, list, z);
                    break;
                }
            default:
                final ygc ygcVar = (ygc) obj2;
                final r71 r71Var = new r71(obj3, i, obj, (byte) 7);
                if (!z) {
                    zgc zgcVar = ygcVar.i;
                    if (!ygcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = ygcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zgcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: wgc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        ygc ygcVar2 = ygcVar;
                                        ygcVar2.getClass();
                                        am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        ygc ygcVar3 = ygcVar;
                                        ygcVar3.getClass();
                                        am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ygc ygcVar4 = ygcVar;
                                        ygcVar4.getClass();
                                        am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = li7.s1(zgcVar.a).o1(ygcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(zgcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: wgc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        ygc ygcVar2 = ygcVar;
                                        ygcVar2.getClass();
                                        am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        ygc ygcVar3 = ygcVar;
                                        ygcVar3.getClass();
                                        am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ygc ygcVar4 = ygcVar;
                                        ygcVar4.getClass();
                                        am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    zgc zgcVar2 = ygcVar.i;
                    if (!ygcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = ygcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(zgcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: wgc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        ygc ygcVar2 = ygcVar;
                                        ygcVar2.getClass();
                                        am.f3(new xgc(ygcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        ygc ygcVar3 = ygcVar;
                                        ygcVar3.getClass();
                                        am.f3(new xgc(ygcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ygc ygcVar4 = ygcVar;
                                        ygcVar4.getClass();
                                        am.f3(new xgc(ygcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = li7.s1(zgcVar2.a).o1(ygcVar.c);
                        ConnectionsManager.getInstance(zgcVar2.a).sendRequestTyped(confirmbotconnection, new yf7(ygcVar, r71Var, (byte) 17));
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

    public /* synthetic */ t42(boolean[] zArr, int i, boolean z, ygc ygcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ygcVar;
    }
}
