// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n42(rdb rdbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = rdbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // d8f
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
                ((b52) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                frb frbVar = (frb) obj2;
                Long l = (Long) obj;
                bf8 bf8Var = ((yd8) obj3).a;
                qzc qzcVar = bf8Var.H2.getAdapter().A0;
                long j = qzcVar != null ? qzcVar.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", frbVar.id);
                hashMap.put("query_id", String.valueOf(frbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                qzc qzcVar2 = bf8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", qzcVar2 != null ? qzcVar2.username : "");
                e eVar = bf8Var.n0.f;
                accountInstance = bf8Var.getAccountInstance();
                long j2 = j;
                vfa.R(this.c, bf8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, frbVar, hashMap, bf8Var.s1.a, eVar, this.b);
                bf8Var.F1.setFieldText("");
                bf8Var.U(l.longValue() <= 0);
                sy6.e0(bf8Var.g2).x0(j2, false);
                break;
            case 2:
                rdb rdbVar = (rdb) obj3;
                List list = (List) obj2;
                tdb tdbVar = rdbVar.q;
                TLObject g2 = gj7.w1(rdbVar.c).g2(rdbVar.D);
                rdbVar.G = false;
                if (g2 == null) {
                    rdbVar.J = 0;
                    rdbVar.H = "";
                    nm.r(tdbVar);
                    nm.h3(tdbVar);
                    break;
                } else {
                    rdbVar.q(i, list, z);
                    break;
                }
            default:
                final v3f v3fVar = (v3f) obj2;
                final a81 a81Var = new a81(obj3, i, obj, (byte) 8);
                if (!z) {
                    w3f w3fVar = v3fVar.i;
                    if (!v3fVar.a) {
                        uld uldVar = new uld();
                        uldVar.hash = v3fVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(w3fVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(uldVar, new RequestDelegate() { // from class: t3f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c2) {
                                    case 0:
                                        v3f v3fVar2 = v3fVar;
                                        v3fVar2.getClass();
                                        nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                        break;
                                    case 1:
                                        v3f v3fVar3 = v3fVar;
                                        v3fVar3.getClass();
                                        nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        v3f v3fVar4 = v3fVar;
                                        v3fVar4.getClass();
                                        nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        fnd fndVar = new fnd();
                        fndVar.deleted = true;
                        fndVar.bot = gj7.w1(w3fVar.a).s1(v3fVar.c);
                        fndVar.recipients = new c2c();
                        ConnectionsManager.getInstance(w3fVar.a).sendRequest(fndVar, new RequestDelegate() { // from class: t3f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        v3f v3fVar2 = v3fVar;
                                        v3fVar2.getClass();
                                        nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                        break;
                                    case 1:
                                        v3f v3fVar3 = v3fVar;
                                        v3fVar3.getClass();
                                        nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        v3f v3fVar4 = v3fVar;
                                        v3fVar4.getClass();
                                        nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    w3f w3fVar2 = v3fVar.i;
                    if (!v3fVar.a) {
                        rjd rjdVar = new rjd();
                        rjdVar.hash = v3fVar.b;
                        rjdVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(w3fVar2.a).sendRequest(rjdVar, new RequestDelegate() { // from class: t3f
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        v3f v3fVar2 = v3fVar;
                                        v3fVar2.getClass();
                                        nm.h3(new u3f(v3fVar2, tLObject, a81Var, tL_error));
                                        break;
                                    case 1:
                                        v3f v3fVar3 = v3fVar;
                                        v3fVar3.getClass();
                                        nm.h3(new u3f(v3fVar3, a81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        v3f v3fVar4 = v3fVar;
                                        v3fVar4.getClass();
                                        nm.h3(new u3f(v3fVar4, a81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        vjd vjdVar = new vjd();
                        vjdVar.bot_id = gj7.w1(w3fVar2.a).s1(v3fVar.c);
                        ConnectionsManager.getInstance(w3fVar2.a).sendRequestTyped(vjdVar, new yf7(v3fVar, a81Var, (byte) 19));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ n42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ n42(boolean[] zArr, int i, boolean z, v3f v3fVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = v3fVar;
    }
}
