// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ora implements nb3 {
    public final kg4 a;
    public final sb3[] e;
    public final ub3[] f;
    public int g;
    public int h;
    public sb3 i;
    public qb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public nra p;
    public nra q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public ora(sb3[] sb3VarArr, ub3[] ub3VarArr) {
        this.e = sb3VarArr;
        this.g = sb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ub3VarArr;
        this.h = ub3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        kg4 kg4Var = new kg4(this);
        this.a = kg4Var;
        kg4Var.start();
    }

    @Override // nb3
    public final void a(long j) {
        synchronized (this.b) {
            v2f.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // nb3
    public final Object d() {
        sb3 sb3Var;
        synchronized (this.b) {
            qb3 qb3Var = this.j;
            if (qb3Var != null) {
                throw qb3Var;
            }
            v2f.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                sb3Var = null;
            } else {
                sb3[] sb3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                sb3Var = sb3VarArr[i2];
            }
            this.i = sb3Var;
        }
        return sb3Var;
    }

    public sb3 f() {
        return new sb3(1, 0);
    }

    @Override // nb3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            sb3 sb3Var = this.i;
            if (sb3Var != null) {
                n(sb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((sb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ub3) this.d.removeFirst()).release();
            }
        }
    }

    public ub3 g() {
        return new SimpleDecoderOutputBuffer(new jw3(this, (byte) 17));
    }

    public qb3 h(Throwable th) {
        return new aq5("Unexpected decode error", th);
    }

    public abstract qb3 i(sb3 sb3Var, ub3 ub3Var, boolean z);

    public final boolean j() {
        qb3 h;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            sb3 sb3Var = (sb3) this.c.removeFirst();
            ub3[] ub3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ub3 ub3Var = ub3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (sb3Var.isEndOfStream()) {
                ub3Var.addFlag(4);
            } else {
                ub3Var.timeUs = sb3Var.e;
                if (sb3Var.isFirstSample()) {
                    ub3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(sb3Var.e)) {
                    ub3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(sb3Var, ub3Var, z);
                } catch (OutOfMemoryError e) {
                    h = h(e);
                } catch (RuntimeException e2) {
                    h = h(e2);
                }
                if (h != null) {
                    synchronized (this.b) {
                        this.j = h;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    ub3Var.release();
                } else {
                    boolean z2 = ub3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ub3Var.release();
                    } else {
                        ub3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ub3Var);
                        nra nraVar = this.p;
                        Executor executor = this.o;
                        if (nraVar != null && executor != null) {
                            executor.execute(nraVar);
                        }
                    }
                }
                n(sb3Var, true);
            }
            return true;
        }
    }

    @Override // nb3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ub3 c() {
        synchronized (this.b) {
            qb3 qb3Var = this.j;
            if (qb3Var != null) {
                throw qb3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ub3) this.d.removeFirst();
        }
    }

    public final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    @Override // nb3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(sb3 sb3Var) {
        synchronized (this.b) {
            qb3 qb3Var = this.j;
            if (qb3Var != null) {
                throw qb3Var;
            }
            v2f.f(sb3Var == this.i);
            this.c.addLast(sb3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(sb3 sb3Var, boolean z) {
        sb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = sb3Var;
        nra nraVar = this.q;
        Executor executor = this.o;
        if (!z || nraVar == null || executor == null) {
            return;
        }
        executor.execute(nraVar);
    }

    public final void o(ub3 ub3Var) {
        synchronized (this.b) {
            ub3Var.clear();
            ub3[] ub3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ub3VarArr[i] = ub3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [nra] */
    /* JADX WARN: Type inference failed for: r4v2, types: [nra] */
    public final void p(final mb3 mb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: nra
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    mb3 mb3Var2 = mb3Var;
                    switch (b2) {
                        case 0:
                            mb3Var2.a();
                            break;
                        default:
                            mb3Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: nra
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    mb3 mb3Var2 = mb3Var;
                    switch (b22) {
                        case 0:
                            mb3Var2.a();
                            break;
                        default:
                            mb3Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        sb3[] sb3VarArr = this.e;
        v2f.p(i2 == sb3VarArr.length);
        for (sb3 sb3Var : sb3VarArr) {
            sb3Var.c(i);
        }
    }

    @Override // nb3
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
