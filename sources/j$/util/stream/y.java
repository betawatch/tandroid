package j$.util.stream;

import java.util.function.DoubleConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class y extends b0 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var, DoubleConsumer doubleConsumer) {
        super(c0Var, 0);
        this.l = (byte) 1;
        this.m = doubleConsumer;
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new x(this, p5Var);
            case 1:
                return new p(this, p5Var, (byte) 1);
            case 2:
                return new b5(this, p5Var, (byte) 5);
            default:
                return new a5(this, p5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(a aVar, int i, Object obj, byte b) {
        super(aVar, i);
        this.l = b;
        this.m = obj;
    }
}
