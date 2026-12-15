// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pg1(Object obj, byte b) {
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
                ih1 ih1Var = (ih1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return klc.l(ih1Var.getMessagesController().X1(l));
                }
                TLRPC.Chat M0 = ih1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (M0 != null) {
                    return M0.title;
                }
                return null;
            default:
                ca0 ca0Var = (ca0) obj2;
                x13 x13Var = (x13) obj;
                ba0 a = ca0Var.a();
                ea0 ea0Var = ca0Var.c;
                da0 a2 = ea0Var.a();
                fa0 fa0Var = ea0Var.a;
                List list = fa0Var.a;
                ha0 ha0Var = fa0Var.b;
                s13 s13Var = fa0Var.c;
                ia0 ia0Var = fa0Var.e;
                List list2 = fa0Var.f;
                if (list2 != null) {
                    a2.a = new fa0(list, ha0Var, s13Var, x13Var, ia0Var, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                irb.b(zu2.m("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
