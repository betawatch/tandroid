package j$.util.stream;

import j$.util.function.Consumer$-CC;
import j$.util.function.IntConsumer$-CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final /* synthetic */ class q7 implements n5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ IntConsumer b;

    public /* synthetic */ q7(IntConsumer intConsumer, byte b) {
        this.a = b;
        this.b = intConsumer;
    }

    @Override // j$.util.stream.n5, j$.util.stream.p5
    public final void accept(int i) {
        byte b = this.a;
        IntConsumer intConsumer = this.b;
        switch (b) {
            case 0:
                intConsumer.accept(i);
                break;
            default:
                ((w6) intConsumer).accept(i);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
        }
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final void end() {
        byte b = this.a;
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        byte b = this.a;
    }

    @Override // j$.util.stream.n5
    public final /* synthetic */ void o(Integer num) {
        switch (this.a) {
            case 0:
                x3.g(this, num);
                break;
            default:
                x3.g(this, num);
                break;
        }
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        byte b = this.a;
        return false;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.a) {
        }
        return IntConsumer$-CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(double d) {
        switch (this.a) {
            case 0:
                x3.d();
                throw null;
            default:
                x3.d();
                throw null;
        }
    }

    @Override // j$.util.stream.p5
    public final /* synthetic */ void accept(long j) {
        switch (this.a) {
            case 0:
                x3.l();
                throw null;
            default:
                x3.l();
                throw null;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void x(Object obj) {
        switch (this.a) {
            case 0:
                o((Integer) obj);
                break;
            default:
                o((Integer) obj);
                break;
        }
    }

    private final void a(long j) {
    }

    private final void b(long j) {
    }

    private final void c() {
    }

    private final void d() {
    }
}
