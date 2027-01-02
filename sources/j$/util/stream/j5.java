package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$-CC;
import j$.util.function.IntConsumer$-CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class j5 implements n5 {
    public final p5 a;

    public j5(p5 p5Var) {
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

    @Override // j$.util.stream.n5
    public final /* synthetic */ void o(Integer num) {
        x3.g(this, num);
    }

    @Override // j$.util.stream.p5
    public boolean q() {
        return this.a.q();
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$-CC.$default$andThen(this, intConsumer);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        o((Integer) obj);
    }
}
