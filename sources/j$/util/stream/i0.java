package j$.util.stream;

import j$.util.function.IntConsumer$-CC;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class i0 extends l0 implements n5 {
    public static final g0 c;
    public static final g0 d;

    static {
        f7 f7Var = f7.INT_VALUE;
        q qVar = new q((byte) 12);
        q qVar2 = new q((byte) 13);
        j$.util.c0 c0Var = j$.util.c0.c;
        c = new g0(true, f7Var, c0Var, qVar, qVar2);
        d = new g0(false, f7Var, c0Var, new q((byte) 12), new q((byte) 13));
    }

    @Override // j$.util.stream.l0, j$.util.stream.p5
    public final void accept(int i) {
        x(Integer.valueOf(i));
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$-CC.$default$andThen(this, intConsumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return new j$.util.c0(((Integer) this.b).intValue());
        }
        return null;
    }
}
