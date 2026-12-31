package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class i8 extends g7 {
    @Override // j$.util.stream.g7
    public final void d() {
        b7 b7Var = new b7();
        this.h = b7Var;
        Objects.requireNonNull(b7Var);
        this.e = this.b.R(new h8(b7Var, (byte) 0));
        this.f = new j$.time.v((byte) 12, this);
    }

    @Override // j$.util.stream.g7
    public final g7 e(Spliterator spliterator) {
        return new i8(this.b, spliterator, this.a);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.h != null || this.i) {
            while (tryAdvance(consumer)) {
            }
            return;
        }
        Objects.requireNonNull(consumer);
        c();
        Objects.requireNonNull(consumer);
        h8 h8Var = new h8(consumer, (byte) 1);
        this.b.Q(this.d, h8Var);
        this.i = true;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean a = a();
        if (!a) {
            return a;
        }
        b7 b7Var = (b7) this.h;
        long j = this.g;
        if (b7Var.c != 0) {
            if (j >= b7Var.count()) {
                throw new IndexOutOfBoundsException(Long.toString(j));
            }
            for (int i = 0; i <= b7Var.c; i++) {
                long j2 = b7Var.d[i];
                Object[] objArr = b7Var.f[i];
                if (j < objArr.length + j2) {
                    obj = objArr[(int) (j - j2)];
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        if (j >= b7Var.b) {
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        obj = b7Var.e[(int) j];
        consumer.x(obj);
        return a;
    }
}
