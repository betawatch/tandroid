package j$.util.stream;

import java.util.function.LongConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class w4 extends y4 implements o5 {
    @Override // j$.util.stream.y4, j$.util.stream.p5
    public final void accept(long j) {
        this.b++;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.time.a.c(this, longConsumer);
    }

    @Override // j$.util.stream.t4, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.b);
    }

    @Override // j$.util.stream.s4
    public final void w(s4 s4Var) {
        this.b += ((y4) s4Var).b;
    }

    @Override // j$.util.stream.o5
    public final /* synthetic */ void x(Long l) {
        x3.i(this, l);
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void x(Object obj) {
        x((Long) obj);
    }
}
