// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class eg1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eg1(Object obj, byte b) {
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
                yg1 yg1Var = (yg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return mhc.l(yg1Var.getMessagesController().X1(l));
                }
                TLRPC.Chat M0 = yg1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (M0 != null) {
                    return M0.title;
                }
                return null;
            default:
                r90 r90Var = (r90) obj2;
                e13 e13Var = (e13) obj;
                q90 a = r90Var.a();
                t90 t90Var = r90Var.c;
                s90 a2 = t90Var.a();
                u90 u90Var = t90Var.a;
                List list = u90Var.a;
                w90 w90Var = u90Var.b;
                z03 z03Var = u90Var.c;
                x90 x90Var = u90Var.e;
                List list2 = u90Var.f;
                if (list2 != null) {
                    a2.a = new u90(list, w90Var, z03Var, e13Var, x90Var, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                knb.g(zt2.n("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
