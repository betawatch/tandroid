package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class c4 extends x3 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c4(f7 f7Var, Object obj, Object obj2, Object obj3, byte b) {
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.i = obj3;
    }

    @Override // j$.util.stream.x3
    public final s4 R() {
        byte b = this.h;
        Object obj = this.j;
        Object obj2 = this.k;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                return new z3((Supplier) obj3, (ObjLongConsumer) obj2, (r) obj);
            case 1:
                return new f4((Supplier) obj3, (ObjDoubleConsumer) obj2, (r) obj);
            case 2:
                return new h4(obj3, (BiFunction) obj2, (BinaryOperator) obj);
            case 3:
                return new l4((Supplier) obj3, (BiConsumer) obj2, (BiConsumer) obj);
            default:
                return new p4((Supplier) obj3, (ObjIntConsumer) obj2, (r) obj);
        }
    }
}
