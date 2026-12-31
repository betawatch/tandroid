package j$.util.stream;

import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class l0 implements m8 {
    public boolean a;
    public Object b;

    @Override // java.util.function.Consumer
    /* renamed from: accept, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void x(Object obj) {
        if (this.a) {
            return;
        }
        this.a = true;
        this.b = obj;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.p5
    public final boolean q() {
        return this.a;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(int i) {
        x3.k();
        throw null;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(long j) {
        x3.l();
        throw null;
    }

    @Override // j$.util.stream.p5
    public /* synthetic */ void accept(double d) {
        x3.d();
        throw null;
    }

    @Override // j$.util.stream.p5
    public final void n(long j) {
    }

    @Override // j$.util.stream.p5
    public final void end() {
    }
}
