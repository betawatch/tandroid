package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class e1 extends k5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1(a aVar, p5 p5Var, byte b) {
        super(p5Var);
        this.b = b;
        this.c = aVar;
    }

    @Override // j$.util.stream.o5, j$.util.stream.p5
    public final void accept(long j) {
        byte b = this.b;
        p5 p5Var = this.a;
        a aVar = this.c;
        switch (b) {
            case 0:
                p5Var.accept((p5) ((LongFunction) ((s) aVar).m).apply(j));
                break;
            default:
                ((LongConsumer) ((h1) aVar).m).accept(j);
                p5Var.accept(j);
                break;
        }
    }
}
