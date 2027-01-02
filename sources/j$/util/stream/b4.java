package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class b4 implements s4, m5 {
    public double a;
    public final /* synthetic */ double b;
    public final /* synthetic */ DoubleBinaryOperator c;

    public b4(double d, DoubleBinaryOperator doubleBinaryOperator) {
        this.b = d;
        this.c = doubleBinaryOperator;
    }

    @Override // j$.util.stream.m5
    public final /* synthetic */ void C(Double d) {
        x3.e(this, d);
    }

    @Override // j$.util.stream.p5
    public final void accept(double d) {
        this.a = this.c.applyAsDouble(this.a, d);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Double.valueOf(this.a);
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
        accept(((b4) s4Var).a);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.time.a.b(this, doubleConsumer);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void x(Object obj) {
        C((Double) obj);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
