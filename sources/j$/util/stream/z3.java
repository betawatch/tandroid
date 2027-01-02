package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class z3 extends t4 implements s4, o5 {
    public final /* synthetic */ Supplier b;
    public final /* synthetic */ ObjLongConsumer c;
    public final /* synthetic */ r d;

    public z3(Supplier supplier, ObjLongConsumer objLongConsumer, r rVar) {
        this.b = supplier;
        this.c = objLongConsumer;
        this.d = rVar;
    }

    @Override // j$.util.stream.p5
    public final void accept(long j) {
        this.c.accept(this.a, j);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        this.a = this.b.get();
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return false;
    }

    @Override // j$.util.stream.s4
    public final void w(s4 s4Var) {
        this.a = this.d.apply(this.a, ((z3) s4Var).a);
    }

    @Override // j$.util.stream.o5
    public final /* synthetic */ void x(Long l) {
        x3.i(this, l);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.time.a.c(this, longConsumer);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void x(Object obj) {
        x((Long) obj);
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
