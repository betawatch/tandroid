package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.function.Consumer$-CC;
import java.util.Comparator;
import java.util.function.Consumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class e8 extends g8 implements Spliterator, Consumer {
    public Object e;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        this.e = obj;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.g8
    public final Spliterator b(Spliterator spliterator) {
        return new e8(spliterator, this);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        l7 l7Var = null;
        while (true) {
            f8 c = c();
            if (c == f8.NO_MORE) {
                return;
            }
            f8 f8Var = f8.MAYBE_MORE;
            Spliterator spliterator = this.a;
            if (c != f8Var) {
                spliterator.forEachRemaining(consumer);
                return;
            }
            if (l7Var == null) {
                l7Var = new l7();
            } else {
                l7Var.a = 0;
            }
            long j = 0;
            while (spliterator.tryAdvance(l7Var)) {
                j++;
                if (j >= 128) {
                    break;
                }
            }
            if (j == 0) {
                return;
            }
            long a = a(j);
            for (int i = 0; i < a; i++) {
                consumer.x(l7Var.b[i]);
            }
        }
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.time.a.m(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i) {
        return j$.time.a.o(this, i);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (c() != f8.NO_MORE && this.a.tryAdvance(this)) {
            if (a(1L) == 1) {
                consumer.x(this.e);
                this.e = null;
                return true;
            }
        }
        return false;
    }
}
