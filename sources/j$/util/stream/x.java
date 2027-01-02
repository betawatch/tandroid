package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class x extends i5 {
    public boolean b;
    public final j$.util.e0 c;
    public final /* synthetic */ y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, p5 p5Var) {
        super(p5Var);
        this.d = yVar;
        p5 p5Var2 = this.a;
        Objects.requireNonNull(p5Var2);
        this.c = new j$.util.e0(p5Var2, (byte) 1);
    }

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        f0 f0Var = (f0) ((j$.time.v) this.d.m).apply(d);
        if (f0Var != null) {
            try {
                boolean z = this.b;
                j$.util.e0 e0Var = this.c;
                if (z) {
                    j$.util.u0 spliterator = f0Var.sequential().spliterator();
                    while (!this.a.q() && spliterator.tryAdvance((DoubleConsumer) e0Var)) {
                    }
                } else {
                    f0Var.sequential().forEach(e0Var);
                }
            } catch (Throwable th) {
                try {
                    f0Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (f0Var != null) {
            f0Var.close();
        }
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final void n(long j) {
        this.a.n(-1L);
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final boolean q() {
        this.b = true;
        return this.a.q();
    }
}
