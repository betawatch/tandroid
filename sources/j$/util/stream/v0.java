package j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class v0 extends j5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(a aVar, p5 p5Var, byte b) {
        super(p5Var);
        this.b = b;
        this.c = aVar;
    }

    @Override // j$.util.stream.n5, j$.util.stream.p5
    public final void accept(int i) {
        byte b = this.b;
        a aVar = this.c;
        p5 p5Var = this.a;
        switch (b) {
            case 0:
                p5Var.accept((p5) ((IntFunction) ((s) aVar).m).apply(i));
                break;
            case 1:
                ((IntConsumer) ((w0) aVar).m).accept(i);
                p5Var.accept(i);
                break;
            default:
                p5Var.accept(((IntUnaryOperator) ((w0) aVar).m).applyAsInt(i));
                break;
        }
    }
}
