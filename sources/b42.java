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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b42(sab sabVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = sabVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // vhc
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
                ((p42) obj3).f0.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ya8 ya8Var = ((t98) obj3).a;
                TLRPC.User user = ya8Var.T2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ya8Var.T2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = ya8Var.z0.f;
                accountInstance = ya8Var.getAccountInstance();
                long j2 = j;
                oca.R(this.c, ya8Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ya8Var.E1.a, eVar, this.b);
                ya8Var.R1.setFieldText("");
                ya8Var.a0(l.longValue() <= 0);
                nv6.d0(ya8Var.s2).w0(j2, false);
                break;
            case 2:
                sab sabVar = (sab) obj3;
                List list = (List) obj2;
                uab uabVar = sabVar.q;
                TLObject c2 = fg7.s1(sabVar.c).c2(sabVar.D);
                sabVar.G = false;
                if (c2 == null) {
                    sabVar.J = 0;
                    sabVar.H = "";
                    gl.r(uabVar);
                    gl.d3(uabVar);
                    break;
                } else {
                    sabVar.q(i, list, z);
                    break;
                }
            default:
                final zdc zdcVar = (zdc) obj2;
                final u61 u61Var = new u61(obj3, i, obj, (byte) 8);
                if (!z) {
                    aec aecVar = zdcVar.i;
                    if (!zdcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = zdcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aecVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: xdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        zdc zdcVar2 = zdcVar;
                                        zdcVar2.getClass();
                                        gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        zdc zdcVar3 = zdcVar;
                                        zdcVar3.getClass();
                                        gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        zdc zdcVar4 = zdcVar;
                                        zdcVar4.getClass();
                                        gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = fg7.s1(aecVar.a).o1(zdcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(aecVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: xdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        zdc zdcVar2 = zdcVar;
                                        zdcVar2.getClass();
                                        gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        zdc zdcVar3 = zdcVar;
                                        zdcVar3.getClass();
                                        gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        zdc zdcVar4 = zdcVar;
                                        zdcVar4.getClass();
                                        gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    aec aecVar2 = zdcVar.i;
                    if (!zdcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = zdcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(aecVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: xdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        zdc zdcVar2 = zdcVar;
                                        zdcVar2.getClass();
                                        gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        zdc zdcVar3 = zdcVar;
                                        zdcVar3.getClass();
                                        gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        zdc zdcVar4 = zdcVar;
                                        zdcVar4.getClass();
                                        gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = fg7.s1(aecVar2.a).o1(zdcVar.c);
                        ConnectionsManager.getInstance(aecVar2.a).sendRequestTyped(confirmbotconnection, new td7(zdcVar, u61Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ b42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ b42(boolean[] zArr, int i, boolean z, zdc zdcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = zdcVar;
    }
}
