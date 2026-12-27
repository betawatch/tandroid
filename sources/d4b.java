// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class d4b implements ne3 {
    public final cm4 a;
    public final se3[] e;
    public final ue3[] f;
    public int g;
    public int h;
    public se3 i;
    public qe3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public c4b p;
    public c4b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public d4b(se3[] se3VarArr, ue3[] ue3VarArr) {
        this.e = se3VarArr;
        this.g = se3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ue3VarArr;
        this.h = ue3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        cm4 cm4Var = new cm4(this);
        this.a = cm4Var;
        cm4Var.start();
    }

    @Override // ne3
    public final void a(long j) {
        synchronized (this.b) {
            v2h.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // ne3
    public final Object d() {
        se3 se3Var;
        synchronized (this.b) {
            qe3 qe3Var = this.j;
            if (qe3Var != null) {
                throw qe3Var;
            }
            v2h.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                se3Var = null;
            } else {
                se3[] se3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                se3Var = se3VarArr[i2];
            }
            this.i = se3Var;
        }
        return se3Var;
    }

    public se3 f() {
        return new se3(1, 0);
    }

    @Override // ne3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            se3 se3Var = this.i;
            if (se3Var != null) {
                n(se3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((se3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ue3) this.d.removeFirst()).release();
            }
        }
    }

    public ue3 g() {
        return new SimpleDecoderOutputBuffer(new tx3((Object) this, (byte) 20));
    }

    public qe3 h(Throwable th) {
        return new iy5("Unexpected decode error", th);
    }

    public abstract qe3 i(se3 se3Var, ue3 ue3Var, boolean z);

    public final boolean j() {
        qe3 h;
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
            se3 se3Var = (se3) this.c.removeFirst();
            ue3[] ue3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ue3 ue3Var = ue3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (se3Var.isEndOfStream()) {
                ue3Var.addFlag(4);
            } else {
                ue3Var.timeUs = se3Var.e;
                if (se3Var.isFirstSample()) {
                    ue3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(se3Var.e)) {
                    ue3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(se3Var, ue3Var, z);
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
                    ue3Var.release();
                } else {
                    boolean z2 = ue3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ue3Var.release();
                    } else {
                        ue3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ue3Var);
                        c4b c4bVar = this.p;
                        Executor executor = this.o;
                        if (c4bVar != null && executor != null) {
                            executor.execute(c4bVar);
                        }
                    }
                }
                n(se3Var, true);
            }
            return true;
        }
    }

    @Override // ne3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ue3 c() {
        synchronized (this.b) {
            qe3 qe3Var = this.j;
            if (qe3Var != null) {
                throw qe3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ue3) this.d.removeFirst();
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

    @Override // ne3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(se3 se3Var) {
        synchronized (this.b) {
            qe3 qe3Var = this.j;
            if (qe3Var != null) {
                throw qe3Var;
            }
            v2h.f(se3Var == this.i);
            this.c.addLast(se3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(se3 se3Var, boolean z) {
        se3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = se3Var;
        c4b c4bVar = this.q;
        Executor executor = this.o;
        if (!z || c4bVar == null || executor == null) {
            return;
        }
        executor.execute(c4bVar);
    }

    public final void o(ue3 ue3Var) {
        synchronized (this.b) {
            ue3Var.clear();
            ue3[] ue3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ue3VarArr[i] = ue3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [c4b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [c4b] */
    public final void p(final me3 me3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: c4b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    me3 me3Var2 = me3Var;
                    switch (b2) {
                        case 0:
                            me3Var2.b();
                            break;
                        default:
                            me3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: c4b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    me3 me3Var2 = me3Var;
                    switch (b22) {
                        case 0:
                            me3Var2.b();
                            break;
                        default:
                            me3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        se3[] se3VarArr = this.e;
        v2h.q(i2 == se3VarArr.length);
        for (se3 se3Var : se3VarArr) {
            se3Var.b(i);
        }
    }

    @Override // ne3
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
