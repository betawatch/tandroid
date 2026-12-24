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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s62 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s62(hpb hpbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = hpbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // kyc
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
                ((g72) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                jn8 jn8Var = ((gm8) obj3).a;
                TLRPC.User user = jn8Var.H2.getAdapter().A0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = jn8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = jn8Var.n0.f;
                accountInstance = jn8Var.getAccountInstance();
                long j2 = j;
                eqa.R(this.c, jn8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, jn8Var.s1.a, eVar, this.b);
                jn8Var.F1.setFieldText("");
                jn8Var.U(l.longValue() <= 0);
                x57.e0(jn8Var.g2).x0(j2, false);
                break;
            case 2:
                hpb hpbVar = (hpb) obj3;
                List list = (List) obj2;
                jpb jpbVar = hpbVar.q;
                TLObject f2 = pq7.v1(hpbVar.c).f2(hpbVar.D);
                hpbVar.G = false;
                if (f2 == null) {
                    hpbVar.J = 0;
                    hpbVar.H = "";
                    cn.r(jpbVar);
                    cn.g3(jpbVar);
                    break;
                } else {
                    hpbVar.q(i, list, z);
                    break;
                }
            default:
                final ztc ztcVar = (ztc) obj2;
                final l91 l91Var = new l91(obj3, i, obj, (byte) 8);
                if (!z) {
                    auc aucVar = ztcVar.i;
                    if (!ztcVar.a) {
                        TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                        tLMethod_account_resetAuthorization.hash = ztcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aucVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(tLMethod_account_resetAuthorization, new RequestDelegate() { // from class: xtc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        ztc ztcVar2 = ztcVar;
                                        ztcVar2.getClass();
                                        cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                        break;
                                    case 1:
                                        ztc ztcVar3 = ztcVar;
                                        ztcVar3.getClass();
                                        cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ztc ztcVar4 = ztcVar;
                                        ztcVar4.getClass();
                                        cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                        tLMethod_account_updateConnectedBot.deleted = true;
                        tLMethod_account_updateConnectedBot.bot = pq7.v1(aucVar.a).r1(ztcVar.c);
                        tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(aucVar.a).sendRequest(tLMethod_account_updateConnectedBot, new RequestDelegate() { // from class: xtc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        ztc ztcVar2 = ztcVar;
                                        ztcVar2.getClass();
                                        cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                        break;
                                    case 1:
                                        ztc ztcVar3 = ztcVar;
                                        ztcVar3.getClass();
                                        cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ztc ztcVar4 = ztcVar;
                                        ztcVar4.getClass();
                                        cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    auc aucVar2 = ztcVar.i;
                    if (!ztcVar.a) {
                        TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
                        tLMethod_account_changeAuthorizationSettings.hash = ztcVar.b;
                        tLMethod_account_changeAuthorizationSettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(aucVar2.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new RequestDelegate() { // from class: xtc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        ztc ztcVar2 = ztcVar;
                                        ztcVar2.getClass();
                                        cn.g3(new ytc(ztcVar2, tLObject, l91Var, tL_error));
                                        break;
                                    case 1:
                                        ztc ztcVar3 = ztcVar;
                                        ztcVar3.getClass();
                                        cn.g3(new ytc(ztcVar3, l91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        ztc ztcVar4 = ztcVar;
                                        ztcVar4.getClass();
                                        cn.g3(new ytc(ztcVar4, l91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_confirmBotConnection tLMethod_account_confirmBotConnection = new TLMethod_account_confirmBotConnection();
                        tLMethod_account_confirmBotConnection.bot_id = pq7.v1(aucVar2.a).r1(ztcVar.c);
                        ConnectionsManager.getInstance(aucVar2.a).sendRequestTyped(tLMethod_account_confirmBotConnection, new nn7(ztcVar, l91Var, (byte) 19));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ s62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ s62(boolean[] zArr, int i, boolean z, ztc ztcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ztcVar;
    }
}
