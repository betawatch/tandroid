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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l32 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l32(n9b n9bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = n9bVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // ngc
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
                ((z32) obj3).R.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                t98 t98Var = ((p88) obj3).a;
                TLRPC.User user = t98Var.T2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = t98Var.T2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = t98Var.z0.f;
                accountInstance = t98Var.getAccountInstance();
                long j2 = j;
                kba.R(this.c, t98Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, t98Var.E1.a, eVar, this.b);
                t98Var.R1.setFieldText("");
                t98Var.a0(l.longValue() <= 0);
                qu6.d0(t98Var.s2).w0(j2, false);
                break;
            case 2:
                n9b n9bVar = (n9b) obj3;
                List list = (List) obj2;
                p9b p9bVar = n9bVar.q;
                TLObject c2 = ef7.s1(n9bVar.c).c2(n9bVar.D);
                n9bVar.G = false;
                if (c2 == null) {
                    n9bVar.J = 0;
                    n9bVar.H = "";
                    hl.r(p9bVar);
                    hl.d3(p9bVar);
                    break;
                } else {
                    n9bVar.q(i, list, z);
                    break;
                }
            default:
                final scc sccVar = (scc) obj2;
                final j61 j61Var = new j61(obj3, i, obj, (byte) 7);
                if (!z) {
                    tcc tccVar = sccVar.i;
                    if (!sccVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = sccVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(tccVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: qcc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        scc sccVar2 = sccVar;
                                        sccVar2.getClass();
                                        hl.d3(new rcc(sccVar2, tLObject, j61Var, tL_error));
                                        break;
                                    case 1:
                                        scc sccVar3 = sccVar;
                                        sccVar3.getClass();
                                        hl.d3(new rcc(sccVar3, j61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        scc sccVar4 = sccVar;
                                        sccVar4.getClass();
                                        hl.d3(new rcc(sccVar4, j61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = ef7.s1(tccVar.a).o1(sccVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(tccVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: qcc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        scc sccVar2 = sccVar;
                                        sccVar2.getClass();
                                        hl.d3(new rcc(sccVar2, tLObject, j61Var, tL_error));
                                        break;
                                    case 1:
                                        scc sccVar3 = sccVar;
                                        sccVar3.getClass();
                                        hl.d3(new rcc(sccVar3, j61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        scc sccVar4 = sccVar;
                                        sccVar4.getClass();
                                        hl.d3(new rcc(sccVar4, j61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    tcc tccVar2 = sccVar.i;
                    if (!sccVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = sccVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(tccVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: qcc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        scc sccVar2 = sccVar;
                                        sccVar2.getClass();
                                        hl.d3(new rcc(sccVar2, tLObject, j61Var, tL_error));
                                        break;
                                    case 1:
                                        scc sccVar3 = sccVar;
                                        sccVar3.getClass();
                                        hl.d3(new rcc(sccVar3, j61Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        scc sccVar4 = sccVar;
                                        sccVar4.getClass();
                                        hl.d3(new rcc(sccVar4, j61Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ef7.s1(tccVar2.a).o1(sccVar.c);
                        ConnectionsManager.getInstance(tccVar2.a).sendRequestTyped(confirmbotconnection, new sc7(sccVar, j61Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ l32(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ l32(boolean[] zArr, int i, boolean z, scc sccVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = sccVar;
    }
}
