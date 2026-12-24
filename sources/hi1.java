// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hi1(Object obj, byte b) {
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
                aj1 aj1Var = (aj1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return uwc.l(aj1Var.getMessagesController().a2(l));
                }
                TLRPC.Chat N0 = aj1Var.getMessagesController().N0(Long.valueOf(-l.longValue()));
                if (N0 != null) {
                    return N0.title;
                }
                return null;
            default:
                nb0 nb0Var = (nb0) obj2;
                f43 f43Var = (f43) obj;
                mb0 a = nb0Var.a();
                pb0 pb0Var = nb0Var.c;
                ob0 a2 = pb0Var.a();
                qb0 qb0Var = pb0Var.a;
                List list = qb0Var.a;
                sb0 sb0Var = qb0Var.b;
                a43 a43Var = qb0Var.c;
                tb0 tb0Var = qb0Var.e;
                List list2 = qb0Var.f;
                if (list2 != null) {
                    a2.a = new qb0(list, sb0Var, a43Var, f43Var, tb0Var, list2);
                    a.d = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                w5c.h(ax2.o("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
