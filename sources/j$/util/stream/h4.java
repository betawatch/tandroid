package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class h4 extends t4 implements s4 {
    public final /* synthetic */ Object b;
    public final /* synthetic */ BiFunction c;
    public final /* synthetic */ BinaryOperator d;

    public h4(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        this.b = obj;
        this.c = biFunction;
        this.d = binaryOperator;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        this.a = this.c.apply(this.a, obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        this.a = this.b;
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return false;
    }

    @Override // j$.util.stream.s4
    public final void w(s4 s4Var) {
        this.a = this.d.apply(this.a, ((h4) s4Var).a);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
