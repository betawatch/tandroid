package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class p extends i5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(a aVar, p5 p5Var, byte b) {
        super(p5Var);
        this.b = b;
        this.c = aVar;
    }

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        byte b = this.b;
        p5 p5Var = this.a;
        a aVar = this.c;
        switch (b) {
            case 0:
                p5Var.accept((p5) ((DoubleFunction) ((s) aVar).m).apply(d));
                break;
            default:
                ((DoubleConsumer) ((y) aVar).m).accept(d);
                p5Var.accept(d);
                break;
        }
    }
}
