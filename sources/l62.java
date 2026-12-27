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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l62(apb apbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = apbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // qhe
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
                ((z62) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                fn8 fn8Var = ((cm8) obj3).a;
                TLRPC.User user = fn8Var.H2.getAdapter().A0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = fn8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = fn8Var.n0.f;
                accountInstance = fn8Var.getAccountInstance();
                long j2 = j;
                wpa.R(this.c, fn8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, fn8Var.s1.a, eVar, this.b);
                fn8Var.F1.setFieldText("");
                fn8Var.U(l.longValue() <= 0);
                q57.e0(fn8Var.g2).x0(j2, false);
                break;
            case 2:
                apb apbVar = (apb) obj3;
                List list = (List) obj2;
                cpb cpbVar = apbVar.q;
                TLObject g2 = kq7.w1(apbVar.c).g2(apbVar.D);
                apbVar.G = false;
                if (g2 == null) {
                    apbVar.J = 0;
                    apbVar.H = "";
                    an.r(cpbVar);
                    an.h3(cpbVar);
                    break;
                } else {
                    apbVar.q(i, list, z);
                    break;
                }
            default:
                final dde ddeVar = (dde) obj2;
                final f91 f91Var = new f91(obj3, i, obj, (byte) 8);
                if (!z) {
                    ede edeVar = ddeVar.i;
                    if (!ddeVar.a) {
                        ptc ptcVar = new ptc();
                        ptcVar.hash = ddeVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(edeVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(ptcVar, new RequestDelegate() { // from class: bde
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        dde ddeVar2 = ddeVar;
                                        ddeVar2.getClass();
                                        an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                        break;
                                    case 1:
                                        dde ddeVar3 = ddeVar;
                                        ddeVar3.getClass();
                                        an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        dde ddeVar4 = ddeVar;
                                        ddeVar4.getClass();
                                        an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        avc avcVar = new avc();
                        avcVar.deleted = true;
                        avcVar.bot = kq7.w1(edeVar.a).s1(ddeVar.c);
                        avcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(edeVar.a).sendRequest(avcVar, new RequestDelegate() { // from class: bde
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        dde ddeVar2 = ddeVar;
                                        ddeVar2.getClass();
                                        an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                        break;
                                    case 1:
                                        dde ddeVar3 = ddeVar;
                                        ddeVar3.getClass();
                                        an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        dde ddeVar4 = ddeVar;
                                        ddeVar4.getClass();
                                        an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    ede edeVar2 = ddeVar.i;
                    if (!ddeVar.a) {
                        hrc hrcVar = new hrc();
                        hrcVar.hash = ddeVar.b;
                        hrcVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(edeVar2.a).sendRequest(hrcVar, new RequestDelegate() { // from class: bde
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        dde ddeVar2 = ddeVar;
                                        ddeVar2.getClass();
                                        an.h3(new cde(ddeVar2, tLObject, f91Var, tL_error));
                                        break;
                                    case 1:
                                        dde ddeVar3 = ddeVar;
                                        ddeVar3.getClass();
                                        an.h3(new cde(ddeVar3, f91Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        dde ddeVar4 = ddeVar;
                                        ddeVar4.getClass();
                                        an.h3(new cde(ddeVar4, f91Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        lrc lrcVar = new lrc();
                        lrcVar.bot_id = kq7.w1(edeVar2.a).s1(ddeVar.c);
                        ConnectionsManager.getInstance(edeVar2.a).sendRequestTyped(lrcVar, new en7(ddeVar, f91Var, (byte) 19));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ l62(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ l62(boolean[] zArr, int i, boolean z, dde ddeVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = ddeVar;
    }
}
