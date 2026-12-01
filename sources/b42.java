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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b42(rab rabVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = rabVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // shc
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
                xa8 xa8Var = ((s98) obj3).a;
                TLRPC.User user = xa8Var.T2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = xa8Var.T2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = xa8Var.z0.f;
                accountInstance = xa8Var.getAccountInstance();
                long j2 = j;
                nca.R(this.c, xa8Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, xa8Var.E1.a, eVar, this.b);
                xa8Var.R1.setFieldText("");
                xa8Var.a0(l.longValue() <= 0);
                ov6.d0(xa8Var.s2).w0(j2, false);
                break;
            case 2:
                rab rabVar = (rab) obj3;
                List list = (List) obj2;
                tab tabVar = rabVar.q;
                TLObject c2 = fg7.s1(rabVar.c).c2(rabVar.D);
                rabVar.G = false;
                if (c2 == null) {
                    rabVar.J = 0;
                    rabVar.H = "";
                    gl.r(tabVar);
                    gl.d3(tabVar);
                    break;
                } else {
                    rabVar.q(i, list, z);
                    break;
                }
            default:
                final xdc xdcVar = (xdc) obj2;
                final u61 u61Var = new u61(obj3, i, obj, (byte) 7);
                if (!z) {
                    ydc ydcVar = xdcVar.i;
                    if (!xdcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = xdcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ydcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: vdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        xdc xdcVar2 = xdcVar;
                                        xdcVar2.getClass();
                                        gl.d3(new wdc(xdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        xdc xdcVar3 = xdcVar;
                                        xdcVar3.getClass();
                                        gl.d3(new wdc(xdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        xdc xdcVar4 = xdcVar;
                                        xdcVar4.getClass();
                                        gl.d3(new wdc(xdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = fg7.s1(ydcVar.a).o1(xdcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(ydcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: vdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        xdc xdcVar2 = xdcVar;
                                        xdcVar2.getClass();
                                        gl.d3(new wdc(xdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        xdc xdcVar3 = xdcVar;
                                        xdcVar3.getClass();
                                        gl.d3(new wdc(xdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        xdc xdcVar4 = xdcVar;
                                        xdcVar4.getClass();
                                        gl.d3(new wdc(xdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    ydc ydcVar2 = xdcVar.i;
                    if (!xdcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = xdcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(ydcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: vdc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        xdc xdcVar2 = xdcVar;
                                        xdcVar2.getClass();
                                        gl.d3(new wdc(xdcVar2, tLObject, u61Var, tL_error));
                                        break;
                                    case 1:
                                        xdc xdcVar3 = xdcVar;
                                        xdcVar3.getClass();
                                        gl.d3(new wdc(xdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        xdc xdcVar4 = xdcVar;
                                        xdcVar4.getClass();
                                        gl.d3(new wdc(xdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = fg7.s1(ydcVar2.a).o1(xdcVar.c);
                        ConnectionsManager.getInstance(ydcVar2.a).sendRequestTyped(confirmbotconnection, new td7(xdcVar, u61Var, (byte) 17));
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

    public /* synthetic */ b42(boolean[] zArr, int i, boolean z, xdc xdcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = xdcVar;
    }
}
