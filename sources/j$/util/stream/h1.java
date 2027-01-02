package j$.util.stream;

import java.util.function.LongConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class h1 extends k1 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(l1 l1Var, LongConsumer longConsumer) {
        super(l1Var, 0);
        this.l = (byte) 1;
        this.m = longConsumer;
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new g1(this, p5Var);
            case 1:
                return new e1(this, p5Var, (byte) 1);
            case 2:
                return new a5(this, p5Var);
            default:
                return new b5(this, p5Var, (byte) 4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(a aVar, int i, Object obj, byte b) {
        super(aVar, i);
        this.l = b;
        this.m = obj;
    }
}
