// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ai1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ai1(Object obj, byte b) {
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
                ti1 ti1Var = (ti1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return nee.l(ti1Var.getMessagesController().b2(l));
                }
                TLRPC.Chat O0 = ti1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    return O0.title;
                }
                return null;
            default:
                lb0 lb0Var = (lb0) obj2;
                w33 w33Var = (w33) obj;
                kb0 a = lb0Var.a();
                nb0 nb0Var = lb0Var.c;
                mb0 a2 = nb0Var.a();
                ob0 ob0Var = nb0Var.a;
                List list = ob0Var.a;
                qb0 qb0Var = ob0Var.b;
                r33 r33Var = ob0Var.c;
                rb0 rb0Var = ob0Var.e;
                List list2 = ob0Var.f;
                if (list2 != null) {
                    a2.a = new ob0(list, qb0Var, r33Var, w33Var, rb0Var, list2);
                    a.d = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                ujd.b(rw2.o("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
