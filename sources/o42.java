// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o42(kfb kfbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = kfbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // ubf
    public final void a(Object obj) {
        j5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((c52) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                ntb ntbVar = (ntb) obj2;
                Long l = (Long) obj;
                tg8 tg8Var = ((qf8) obj3).a;
                k2d k2dVar = tg8Var.H2.getAdapter().A0;
                long j = k2dVar != null ? k2dVar.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", ntbVar.id);
                hashMap.put("query_id", String.valueOf(ntbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                k2d k2dVar2 = tg8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", k2dVar2 != null ? k2dVar2.username : "");
                e eVar = tg8Var.n0.f;
                accountInstance = tg8Var.getAccountInstance();
                long j2 = j;
                oha.R(this.c, tg8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, ntbVar, hashMap, tg8Var.s1.a, eVar, this.b);
                tg8Var.F1.setFieldText("");
                tg8Var.U(l.longValue() <= 0);
                zz6.e0(tg8Var.g2).x0(j2, false);
                break;
            case 2:
                kfb kfbVar = (kfb) obj3;
                List list = (List) obj2;
                mfb mfbVar = kfbVar.q;
                TLObject g2 = mk7.w1(kfbVar.c).g2(kfbVar.D);
                kfbVar.G = false;
                if (g2 == null) {
                    kfbVar.J = 0;
                    kfbVar.H = "";
                    nm.r(mfbVar);
                    nm.h3(mfbVar);
                    break;
                } else {
                    kfbVar.q(i, list, z);
                    break;
                }
            default:
                final n7f n7fVar = (n7f) obj2;
                final b81 b81Var = new b81(obj3, i, obj, (byte) 8);
                if (!z) {
                    o7f o7fVar = n7fVar.i;
                    if (!n7fVar.a) {
                        pod podVar = new pod();
                        podVar.hash = n7fVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o7fVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(podVar, new RequestDelegate() { // from class: l7f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        n7f n7fVar2 = n7fVar;
                                        n7fVar2.getClass();
                                        nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                        break;
                                    case 1:
                                        n7f n7fVar3 = n7fVar;
                                        n7fVar3.getClass();
                                        nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        n7f n7fVar4 = n7fVar;
                                        n7fVar4.getClass();
                                        nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        aqd aqdVar = new aqd();
                        aqdVar.deleted = true;
                        aqdVar.bot = mk7.w1(o7fVar.a).s1(n7fVar.c);
                        aqdVar.recipients = new t4c();
                        ConnectionsManager.getInstance(o7fVar.a).sendRequest(aqdVar, new RequestDelegate() { // from class: l7f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        n7f n7fVar2 = n7fVar;
                                        n7fVar2.getClass();
                                        nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                        break;
                                    case 1:
                                        n7f n7fVar3 = n7fVar;
                                        n7fVar3.getClass();
                                        nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        n7f n7fVar4 = n7fVar;
                                        n7fVar4.getClass();
                                        nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    o7f o7fVar2 = n7fVar.i;
                    if (!n7fVar.a) {
                        mmd mmdVar = new mmd();
                        mmdVar.hash = n7fVar.b;
                        mmdVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(o7fVar2.a).sendRequest(mmdVar, new RequestDelegate() { // from class: l7f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        n7f n7fVar2 = n7fVar;
                                        n7fVar2.getClass();
                                        nm.h3(new m7f(n7fVar2, tLObject, b81Var, tL_error));
                                        break;
                                    case 1:
                                        n7f n7fVar3 = n7fVar;
                                        n7fVar3.getClass();
                                        nm.h3(new m7f(n7fVar3, b81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        n7f n7fVar4 = n7fVar;
                                        n7fVar4.getClass();
                                        nm.h3(new m7f(n7fVar4, b81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        qmd qmdVar = new qmd();
                        qmdVar.bot_id = mk7.w1(o7fVar2.a).s1(n7fVar.c);
                        ConnectionsManager.getInstance(o7fVar2.a).sendRequestTyped(qmdVar, new fh7(n7fVar, b81Var, (byte) 20));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ o42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ o42(boolean[] zArr, int i, boolean z, n7f n7fVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = n7fVar;
    }
}
