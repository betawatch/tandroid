// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final /* synthetic */ Function andThen(Function function) {
        byte b = this.a;
        return Function$-CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                wg1 wg1Var = (wg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return nec.l(wg1Var.getMessagesController().Y1(l));
                }
                TLRPC.Chat N0 = wg1Var.getMessagesController().N0(Long.valueOf(-l.longValue()));
                if (N0 != null) {
                    return N0.title;
                }
                return null;
            default:
                t90 t90Var = (t90) obj2;
                m03 m03Var = (m03) obj;
                s90 a = t90Var.a();
                v90 v90Var = t90Var.c;
                u90 a2 = v90Var.a();
                w90 w90Var = v90Var.a;
                List list = w90Var.a;
                y90 y90Var = w90Var.b;
                h03 h03Var = w90Var.c;
                z90 z90Var = w90Var.e;
                List list2 = w90Var.f;
                if (list2 != null) {
                    a2.a = new w90(list, y90Var, h03Var, m03Var, z90Var, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                okb.g(ht2.o("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
