package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class e9 extends g9 implements LongConsumer, j$.util.z0 {
    public long e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e9(Spliterator spliterator, byte b) {
        super(spliterator);
        this.f = b;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.d = (this.d + 1) & 63;
        this.e = j;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.time.a.c(this, longConsumer);
    }

    @Override // j$.util.stream.g9
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f) {
            case 0:
                return new e9((j$.util.z0) spliterator, this, (byte) 0);
            default:
                return new e9((j$.util.z0) spliterator, this, (byte) 1);
        }
    }

    @Override // j$.util.c1
    public final void forEachRemaining(LongConsumer longConsumer) {
        while (tryAdvance(longConsumer)) {
        }
    }

    @Override // j$.util.z0
    public final boolean tryAdvance(LongConsumer longConsumer) {
        byte b = this.f;
        Spliterator spliterator = this.a;
        LongPredicate longPredicate = null;
        switch (b) {
            case 0:
                if (!this.c) {
                    return ((j$.util.z0) spliterator).tryAdvance(longConsumer);
                }
                this.c = false;
                boolean tryAdvance = ((j$.util.z0) spliterator).tryAdvance((LongConsumer) this);
                if (!tryAdvance) {
                    return tryAdvance;
                }
                boolean a = a();
                long j = this.e;
                if (a) {
                    longPredicate.test(j);
                    throw null;
                }
                longConsumer.accept(j);
                return tryAdvance;
            default:
                if (this.c && a() && ((j$.util.z0) spliterator).tryAdvance((LongConsumer) this)) {
                    longPredicate.test(this.e);
                    throw null;
                }
                this.c = false;
                return false;
        }
    }

    @Override // j$.util.stream.g9, j$.util.Spliterator
    public final j$.util.z0 trySplit() {
        switch (this.f) {
            case 0:
                return (j$.util.z0) trySplit();
            default:
                if (this.b.get()) {
                    return null;
                }
                return (j$.util.z0) super.trySplit();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e9(Spliterator spliterator, g9 g9Var, byte b) {
        super(spliterator, g9Var);
        this.f = b;
    }

    @Override // j$.util.stream.g9, j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.time.a.j(this, consumer);
    }

    @Override // j$.util.stream.g9, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // j$.util.stream.g9, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        switch (this.f) {
            case 0:
                return (j$.util.c1) trySplit();
            default:
                return trySplit();
        }
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.time.a.A(this, consumer);
    }

    @Override // j$.util.c1
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f) {
            case 1:
                tryAdvance((LongConsumer) obj);
                return false;
            default:
                return tryAdvance((LongConsumer) obj);
        }
    }
}
