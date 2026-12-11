// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lg1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lg1(Object obj, byte b) {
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
                fh1 fh1Var = (fh1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return rjc.l(fh1Var.getMessagesController().X1(l));
                }
                TLRPC.Chat M0 = fh1Var.getMessagesController().M0(Long.valueOf(-l.longValue()));
                if (M0 != null) {
                    return M0.title;
                }
                return null;
            default:
                ba0 ba0Var = (ba0) obj2;
                l13 l13Var = (l13) obj;
                aa0 a = ba0Var.a();
                da0 da0Var = ba0Var.c;
                ca0 a2 = da0Var.a();
                ea0 ea0Var = da0Var.a;
                List list = ea0Var.a;
                ga0 ga0Var = ea0Var.b;
                g13 g13Var = ea0Var.c;
                ha0 ha0Var = ea0Var.e;
                List list2 = ea0Var.f;
                if (list2 != null) {
                    a2.a = new ea0(list, ga0Var, g13Var, l13Var, ha0Var, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                xpb.d(ku2.n("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
