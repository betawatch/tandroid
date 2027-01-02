package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class d5 extends l5 {
    public boolean b;
    public final j$.util.i0 c;
    public final /* synthetic */ w0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(w0 w0Var, p5 p5Var) {
        super(p5Var);
        this.d = w0Var;
        p5 p5Var2 = this.a;
        Objects.requireNonNull(p5Var2);
        this.c = new j$.util.i0(p5Var2, (byte) 1);
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        IntStream intStream = (IntStream) ((j$.time.v) this.d.m).apply((j$.time.v) obj);
        if (intStream != null) {
            try {
                boolean z = this.b;
                j$.util.i0 i0Var = this.c;
                if (z) {
                    Spliterator.OfInt spliterator = intStream.sequential().spliterator();
                    while (!this.a.q() && spliterator.tryAdvance((IntConsumer) i0Var)) {
                    }
                } else {
                    intStream.sequential().forEach(i0Var);
                }
            } catch (Throwable th) {
                try {
                    intStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (intStream != null) {
            intStream.close();
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        this.a.n(-1L);
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final boolean q() {
        this.b = true;
        return this.a.q();
    }
}
