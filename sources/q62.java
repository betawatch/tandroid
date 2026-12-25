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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q62 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q62(iob iobVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = iobVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // cxc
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
                ((e72) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                jm8 jm8Var = ((gl8) obj3).a;
                TLRPC.User user = jm8Var.H2.getAdapter().A0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = jm8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = jm8Var.n0.f;
                accountInstance = jm8Var.getAccountInstance();
                long j2 = j;
                epa.R(this.c, jm8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, jm8Var.s1.a, eVar, this.b);
                jm8Var.F1.setFieldText("");
                jm8Var.U(l.longValue() <= 0);
                i57.e0(jm8Var.g2).x0(j2, false);
                break;
            case 2:
                iob iobVar = (iob) obj3;
                List list = (List) obj2;
                kob kobVar = iobVar.q;
                TLObject g2 = cq7.w1(iobVar.c).g2(iobVar.D);
                iobVar.G = false;
                if (g2 == null) {
                    iobVar.J = 0;
                    iobVar.H = "";
                    cn.r(kobVar);
                    cn.g3(kobVar);
                    break;
                } else {
                    iobVar.q(i, list, z);
                    break;
                }
            default:
                final qsc qscVar = (qsc) obj2;
                final j91 j91Var = new j91(obj3, i, obj, (byte) 8);
                if (!z) {
                    rsc rscVar = qscVar.i;
                    if (!qscVar.a) {
                        TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                        tLMethod_account_resetAuthorization.hash = qscVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rscVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(tLMethod_account_resetAuthorization, new RequestDelegate() { // from class: osc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        qsc qscVar2 = qscVar;
                                        qscVar2.getClass();
                                        cn.g3(new psc(qscVar2, tLObject, j91Var, tL_error));
                                        break;
                                    case 1:
                                        qsc qscVar3 = qscVar;
                                        qscVar3.getClass();
                                        cn.g3(new psc(qscVar3, j91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qsc qscVar4 = qscVar;
                                        qscVar4.getClass();
                                        cn.g3(new psc(qscVar4, j91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                        tLMethod_account_updateConnectedBot.deleted = true;
                        tLMethod_account_updateConnectedBot.bot = cq7.w1(rscVar.a).s1(qscVar.c);
                        tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(rscVar.a).sendRequest(tLMethod_account_updateConnectedBot, new RequestDelegate() { // from class: osc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        qsc qscVar2 = qscVar;
                                        qscVar2.getClass();
                                        cn.g3(new psc(qscVar2, tLObject, j91Var, tL_error));
                                        break;
                                    case 1:
                                        qsc qscVar3 = qscVar;
                                        qscVar3.getClass();
                                        cn.g3(new psc(qscVar3, j91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qsc qscVar4 = qscVar;
                                        qscVar4.getClass();
                                        cn.g3(new psc(qscVar4, j91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    rsc rscVar2 = qscVar.i;
                    if (!qscVar.a) {
                        TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
                        tLMethod_account_changeAuthorizationSettings.hash = qscVar.b;
                        tLMethod_account_changeAuthorizationSettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(rscVar2.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new RequestDelegate() { // from class: osc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        qsc qscVar2 = qscVar;
                                        qscVar2.getClass();
                                        cn.g3(new psc(qscVar2, tLObject, j91Var, tL_error));
                                        break;
                                    case 1:
                                        qsc qscVar3 = qscVar;
                                        qscVar3.getClass();
                                        cn.g3(new psc(qscVar3, j91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        qsc qscVar4 = qscVar;
                                        qscVar4.getClass();
                                        cn.g3(new psc(qscVar4, j91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TLMethod_account_confirmBotConnection tLMethod_account_confirmBotConnection = new TLMethod_account_confirmBotConnection();
                        tLMethod_account_confirmBotConnection.bot_id = cq7.w1(rscVar2.a).s1(qscVar.c);
                        ConnectionsManager.getInstance(rscVar2.a).sendRequestTyped(tLMethod_account_confirmBotConnection, new ym7(qscVar, j91Var, (byte) 19));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ q62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ q62(boolean[] zArr, int i, boolean z, qsc qscVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = qscVar;
    }
}
