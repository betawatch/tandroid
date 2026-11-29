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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h42 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h42(n8b n8bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = n8bVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // rfc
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
                ((v42) obj3).R.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                x88 x88Var = ((s78) obj3).a;
                TLRPC.User user = x88Var.T2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = x88Var.T2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = x88Var.z0.f;
                accountInstance = x88Var.getAccountInstance();
                long j2 = j;
                jaa.R(this.c, x88Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, x88Var.E1.a, eVar, this.b);
                x88Var.R1.setFieldText("");
                x88Var.a0(l.longValue() <= 0);
                iu6.d0(x88Var.s2).w0(j2, false);
                break;
            case 2:
                n8b n8bVar = (n8b) obj3;
                List list = (List) obj2;
                p8b p8bVar = n8bVar.q;
                TLObject d2 = ye7.t1(n8bVar.c).d2(n8bVar.D);
                n8bVar.G = false;
                if (d2 == null) {
                    n8bVar.J = 0;
                    n8bVar.H = "";
                    hm.r(p8bVar);
                    hm.c3(p8bVar);
                    break;
                } else {
                    n8bVar.q(i, list, z);
                    break;
                }
            default:
                final wbc wbcVar = (wbc) obj2;
                final i71 i71Var = new i71(obj3, i, obj, (byte) 7);
                if (!z) {
                    xbc xbcVar = wbcVar.i;
                    if (!wbcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = wbcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xbcVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: ubc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        wbc wbcVar2 = wbcVar;
                                        wbcVar2.getClass();
                                        hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                        break;
                                    case 1:
                                        wbc wbcVar3 = wbcVar;
                                        wbcVar3.getClass();
                                        hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        wbc wbcVar4 = wbcVar;
                                        wbcVar4.getClass();
                                        hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = ye7.t1(xbcVar.a).p1(wbcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(xbcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: ubc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        wbc wbcVar2 = wbcVar;
                                        wbcVar2.getClass();
                                        hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                        break;
                                    case 1:
                                        wbc wbcVar3 = wbcVar;
                                        wbcVar3.getClass();
                                        hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        wbc wbcVar4 = wbcVar;
                                        wbcVar4.getClass();
                                        hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    xbc xbcVar2 = wbcVar.i;
                    if (!wbcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = wbcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(xbcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: ubc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        wbc wbcVar2 = wbcVar;
                                        wbcVar2.getClass();
                                        hm.c3(new vbc(wbcVar2, tLObject, i71Var, tL_error));
                                        break;
                                    case 1:
                                        wbc wbcVar3 = wbcVar;
                                        wbcVar3.getClass();
                                        hm.c3(new vbc(wbcVar3, i71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        wbc wbcVar4 = wbcVar;
                                        wbcVar4.getClass();
                                        hm.c3(new vbc(wbcVar4, i71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ye7.t1(xbcVar2.a).p1(wbcVar.c);
                        ConnectionsManager.getInstance(xbcVar2.a).sendRequestTyped(confirmbotconnection, new yb7(wbcVar, i71Var, (byte) 18));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ h42(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ h42(boolean[] zArr, int i, boolean z, wbc wbcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = wbcVar;
    }
}
