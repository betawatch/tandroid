package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.LongConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class a5 extends l5 {
    public final /* synthetic */ byte b = 0;
    public boolean c;
    public final Object d;
    public final /* synthetic */ a e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(h1 h1Var, p5 p5Var) {
        super(p5Var);
        this.e = h1Var;
        p5 p5Var2 = this.a;
        Objects.requireNonNull(p5Var2);
        this.d = new j$.util.m0(p5Var2, (byte) 1);
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        byte b = this.b;
        p5 p5Var = this.a;
        a aVar = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                j$.util.m0 m0Var = (j$.util.m0) obj2;
                LongStream longStream = (LongStream) ((j$.time.v) ((h1) aVar).m).apply((j$.time.v) obj);
                if (longStream != null) {
                    try {
                        if (this.c) {
                            j$.util.z0 spliterator = longStream.sequential().spliterator();
                            while (!p5Var.q() && spliterator.tryAdvance((LongConsumer) m0Var)) {
                            }
                        } else {
                            longStream.sequential().forEach(m0Var);
                        }
                    } catch (Throwable th) {
                        try {
                            longStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (longStream != null) {
                    longStream.close();
                    return;
                }
                return;
            default:
                j$.util.e0 e0Var = (j$.util.e0) obj2;
                f0 f0Var = (f0) ((j$.time.v) ((y) aVar).m).apply((j$.time.v) obj);
                if (f0Var != null) {
                    try {
                        if (this.c) {
                            j$.util.u0 spliterator2 = f0Var.sequential().spliterator();
                            while (!p5Var.q() && spliterator2.tryAdvance((DoubleConsumer) e0Var)) {
                            }
                        } else {
                            f0Var.sequential().forEach(e0Var);
                        }
                    } catch (Throwable th3) {
                        try {
                            f0Var.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (f0Var != null) {
                    f0Var.close();
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        switch (this.b) {
            case 0:
                this.a.n(-1L);
                break;
            default:
                this.a.n(-1L);
                break;
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final boolean q() {
        switch (this.b) {
            case 0:
                this.c = true;
                break;
            default:
                this.c = true;
                break;
        }
        return this.a.q();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(y yVar, p5 p5Var) {
        super(p5Var);
        this.e = yVar;
        p5 p5Var2 = this.a;
        Objects.requireNonNull(p5Var2);
        this.d = new j$.util.e0(p5Var2, (byte) 1);
    }
}
