// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k32 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k32(g8b g8bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = g8bVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // yjf
    public final void a(Object obj) {
        l5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((y32) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                pmb pmbVar = (pmb) obj2;
                Long l = (Long) obj;
                xb8 xb8Var = ((ya8) obj3).a;
                s8d s8dVar = xb8Var.H2.getAdapter().A0;
                long j = s8dVar != null ? s8dVar.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", pmbVar.id);
                hashMap.put("query_id", String.valueOf(pmbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                s8d s8dVar2 = xb8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", s8dVar2 != null ? s8dVar2.username : "");
                e eVar = xb8Var.n0.f;
                accountInstance = xb8Var.getAccountInstance();
                long j2 = j;
                hba.R(this.c, xb8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, pmbVar, xb8Var.s1.a, hashMap, eVar, this.b);
                xb8Var.F1.setFieldText("");
                xb8Var.U(l.longValue() <= 0);
                cw6.e0(xb8Var.g2).x0(j2, false);
                break;
            case 2:
                g8b g8bVar = (g8b) obj3;
                List list = (List) obj2;
                i8b i8bVar = g8bVar.q;
                TLObject g2 = gg7.w1(g8bVar.c).g2(g8bVar.D);
                g8bVar.G = false;
                if (g2 == null) {
                    g8bVar.J = 0;
                    g8bVar.H = "";
                    pm.r(i8bVar);
                    pm.h3(i8bVar);
                    break;
                } else {
                    g8bVar.q(i, list, z);
                    break;
                }
            default:
                final sff sffVar = (sff) obj2;
                final p71 p71Var = new p71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (!z) {
                    tff tffVar = sffVar.i;
                    if (!sffVar.a) {
                        rxd rxdVar = new rxd();
                        rxdVar.hash = sffVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(tffVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(rxdVar, new RequestDelegate() { // from class: qff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (c2) {
                                    case 0:
                                        sff sffVar2 = sffVar;
                                        sffVar2.getClass();
                                        pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                        break;
                                    case 1:
                                        sff sffVar3 = sffVar;
                                        sffVar3.getClass();
                                        pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                        break;
                                    default:
                                        sff sffVar4 = sffVar;
                                        sffVar4.getClass();
                                        pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        czd czdVar = new czd();
                        czdVar.deleted = true;
                        czdVar.bot = gg7.w1(tffVar.a).s1(sffVar.c);
                        czdVar.recipients = new xzb();
                        ConnectionsManager.getInstance(tffVar.a).sendRequest(czdVar, new RequestDelegate() { // from class: qff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (b2) {
                                    case 0:
                                        sff sffVar2 = sffVar;
                                        sffVar2.getClass();
                                        pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                        break;
                                    case 1:
                                        sff sffVar3 = sffVar;
                                        sffVar3.getClass();
                                        pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                        break;
                                    default:
                                        sff sffVar4 = sffVar;
                                        sffVar4.getClass();
                                        pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    tff tffVar2 = sffVar.i;
                    if (!sffVar.a) {
                        ovd ovdVar = new ovd();
                        ovdVar.hash = sffVar.b;
                        ovdVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(tffVar2.a).sendRequest(ovdVar, new RequestDelegate() { // from class: qff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (b3) {
                                    case 0:
                                        sff sffVar2 = sffVar;
                                        sffVar2.getClass();
                                        pm.h3(new rff(sffVar2, tLObject, p71Var, jxbVar));
                                        break;
                                    case 1:
                                        sff sffVar3 = sffVar;
                                        sffVar3.getClass();
                                        pm.h3(new rff(sffVar3, p71Var, tLObject, jxbVar, (byte) 2));
                                        break;
                                    default:
                                        sff sffVar4 = sffVar;
                                        sffVar4.getClass();
                                        pm.h3(new rff(sffVar4, p71Var, tLObject, jxbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        svd svdVar = new svd();
                        svdVar.bot_id = gg7.w1(tffVar2.a).s1(sffVar.c);
                        ConnectionsManager.getInstance(tffVar2.a).sendRequestTyped(svdVar, new cd7(sffVar, p71Var, (byte) 20));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ k32(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ k32(boolean[] zArr, int i, boolean z, sff sffVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = sffVar;
    }
}
