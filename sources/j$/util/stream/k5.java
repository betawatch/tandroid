package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class k5 implements o5 {
    public final p5 a;

    public k5(p5 p5Var) {
        this.a = (p5) Objects.requireNonNull(p5Var);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public void end() {
        this.a.end();
    }

    @Override // j$.util.stream.p5
    public void n(long j) {
        this.a.n(j);
    }

    @Override // j$.util.stream.p5
    public boolean q() {
        return this.a.q();
    }

    @Override // j$.util.stream.o5
    public final /* synthetic */ void x(Long l) {
        x3.i(this, l);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.time.a.c(this, longConsumer);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        x((Long) obj);
    }
}
