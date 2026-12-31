package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class b5 extends l5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(a aVar, p5 p5Var, byte b) {
        super(p5Var);
        this.b = b;
        this.c = aVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.b;
        a aVar = this.c;
        p5 p5Var = this.a;
        switch (b) {
            case 0:
                ((Consumer) ((s) aVar).m).accept(obj);
                p5Var.accept((p5) obj);
                break;
            case 1:
                if (((Predicate) ((s) aVar).m).test(obj)) {
                    p5Var.accept((p5) obj);
                    break;
                }
                break;
            case 2:
                p5Var.accept((p5) ((Function) ((s) aVar).m).apply(obj));
                break;
            case 3:
                p5Var.accept(((ToIntFunction) ((w0) aVar).m).applyAsInt(obj));
                break;
            case 4:
                p5Var.accept(((ToLongFunction) ((h1) aVar).m).applyAsLong(obj));
                break;
            default:
                p5Var.accept(((ToDoubleFunction) ((y) aVar).m).applyAsDouble(obj));
                break;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        switch (this.b) {
            case 1:
                this.a.n(-1L);
                break;
            default:
                super.n(j);
                break;
        }
    }
}
