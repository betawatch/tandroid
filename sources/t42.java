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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t42(sfb sfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = sfbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // cnc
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
                hf8 hf8Var = ((de8) obj3).a;
                TLRPC.User user = hf8Var.E2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = hf8Var.E2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = hf8Var.k0.f;
                accountInstance = hf8Var.getAccountInstance();
                long j2 = j;
                tga.R(this.c, hf8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, hf8Var.p1.a, eVar, this.b);
                hf8Var.C1.setFieldText("");
                hf8Var.U(l.longValue() <= 0);
                sy6.d0(hf8Var.d2).w0(j2, false);
                break;
            case 2:
                sfb sfbVar = (sfb) obj3;
                List list = (List) obj2;
                ufb ufbVar = sfbVar.q;
                TLObject c2 = oj7.s1(sfbVar.c).c2(sfbVar.D);
                sfbVar.G = false;
                if (c2 == null) {
                    sfbVar.J = 0;
                    sfbVar.H = "";
                    bm.r(ufbVar);
                    bm.f3(ufbVar);
                    break;
                } else {
                    sfbVar.q(i, list, z);
                    break;
                }
            default:
                final cjc cjcVar = (cjc) obj2;
                final u71 u71Var = new u71(obj3, i, obj, (byte) 7);
                if (!z) {
                    djc djcVar = cjcVar.i;
                    if (!cjcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = cjcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: ajc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        cjc cjcVar2 = cjcVar;
                                        cjcVar2.getClass();
                                        bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        cjc cjcVar3 = cjcVar;
                                        cjcVar3.getClass();
                                        bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        cjc cjcVar4 = cjcVar;
                                        cjcVar4.getClass();
                                        bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = oj7.s1(djcVar.a).o1(cjcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(djcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: ajc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        cjc cjcVar2 = cjcVar;
                                        cjcVar2.getClass();
                                        bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        cjc cjcVar3 = cjcVar;
                                        cjcVar3.getClass();
                                        bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        cjc cjcVar4 = cjcVar;
                                        cjcVar4.getClass();
                                        bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    djc djcVar2 = cjcVar.i;
                    if (!cjcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = cjcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(djcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: ajc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        cjc cjcVar2 = cjcVar;
                                        cjcVar2.getClass();
                                        bm.f3(new bjc(cjcVar2, tLObject, u71Var, tL_error));
                                        break;
                                    case 1:
                                        cjc cjcVar3 = cjcVar;
                                        cjcVar3.getClass();
                                        bm.f3(new bjc(cjcVar3, u71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        cjc cjcVar4 = cjcVar;
                                        cjcVar4.getClass();
                                        bm.f3(new bjc(cjcVar4, u71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = oj7.s1(djcVar2.a).o1(cjcVar.c);
                        ConnectionsManager.getInstance(djcVar2.a).sendRequestTyped(confirmbotconnection, new eh7(cjcVar, u71Var, (byte) 17));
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

    public /* synthetic */ t42(boolean[] zArr, int i, boolean z, cjc cjcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = cjcVar;
    }
}
