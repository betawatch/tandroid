// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qf1(Object obj, byte b) {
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
                kg1 kg1Var = (kg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return rgc.l(kg1Var.getMessagesController().X1(l));
                }
                TLRPC.Chat M0 = kg1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (M0 != null) {
                    return M0.title;
                }
                return null;
            default:
                d90 d90Var = (d90) obj2;
                k03 k03Var = (k03) obj;
                c90 a = d90Var.a();
                f90 f90Var = d90Var.c;
                e90 a2 = f90Var.a();
                g90 g90Var = f90Var.a;
                List list = g90Var.a;
                i90 i90Var = g90Var.b;
                f03 f03Var = g90Var.c;
                j90 j90Var = g90Var.e;
                List list2 = g90Var.f;
                if (list2 != null) {
                    a2.a = new g90(list, i90Var, f03Var, k03Var, j90Var, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                rmb.g(et2.n("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
