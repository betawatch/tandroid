package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class y4 extends t4 implements s4 {
    public long b;

    public /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
        this.b = 0L;
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    public /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
