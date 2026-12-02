package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes4.dex */
public final class p extends g5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(a aVar, n5 n5Var, byte b) {
        super(n5Var);
        this.b = b;
        this.c = aVar;
    }

    @Override // j$.util.stream.k5, java.util.function.DoubleConsumer
    public final void accept(double d) {
        byte b = this.b;
        n5 n5Var = this.a;
        a aVar = this.c;
        switch (b) {
            case 0:
                n5Var.accept((n5) ((DoubleFunction) ((s) aVar).m).apply(d));
                break;
            default:
                ((DoubleConsumer) ((y) aVar).m).accept(d);
                n5Var.accept(d);
                break;
        }
    }
}
