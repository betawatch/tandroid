// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class j5b implements we3 {
    public final km4 a;
    public final bf3[] e;
    public final df3[] f;
    public int g;
    public int h;
    public bf3 i;
    public ze3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public i5b p;
    public i5b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public j5b(bf3[] bf3VarArr, df3[] df3VarArr) {
        this.e = bf3VarArr;
        this.g = bf3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = df3VarArr;
        this.h = df3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        km4 km4Var = new km4(this);
        this.a = km4Var;
        km4Var.start();
    }

    @Override // we3
    public final void a(long j) {
        synchronized (this.b) {
            alf.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // we3
    public final Object d() {
        bf3 bf3Var;
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var != null) {
                throw ze3Var;
            }
            alf.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                bf3Var = null;
            } else {
                bf3[] bf3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                bf3Var = bf3VarArr[i2];
            }
            this.i = bf3Var;
        }
        return bf3Var;
    }

    public bf3 f() {
        return new bf3(1, 0);
    }

    @Override // we3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            bf3 bf3Var = this.i;
            if (bf3Var != null) {
                n(bf3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((bf3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((df3) this.d.removeFirst()).release();
            }
        }
    }

    public df3 g() {
        return new SimpleDecoderOutputBuffer(new ay3((Object) this, (byte) 20));
    }

    public ze3 h(Throwable th) {
        return new ty5("Unexpected decode error", th);
    }

    public abstract ze3 i(bf3 bf3Var, df3 df3Var, boolean z);

    public final boolean j() {
        ze3 h;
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
            bf3 bf3Var = (bf3) this.c.removeFirst();
            df3[] df3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            df3 df3Var = df3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (bf3Var.isEndOfStream()) {
                df3Var.addFlag(4);
            } else {
                df3Var.timeUs = bf3Var.e;
                if (bf3Var.isFirstSample()) {
                    df3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(bf3Var.e)) {
                    df3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(bf3Var, df3Var, z);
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
                    df3Var.release();
                } else {
                    boolean z2 = df3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        df3Var.release();
                    } else {
                        df3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(df3Var);
                        i5b i5bVar = this.p;
                        Executor executor = this.o;
                        if (i5bVar != null && executor != null) {
                            executor.execute(i5bVar);
                        }
                    }
                }
                n(bf3Var, true);
            }
            return true;
        }
    }

    @Override // we3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final df3 c() {
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var != null) {
                throw ze3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (df3) this.d.removeFirst();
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

    @Override // we3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(bf3 bf3Var) {
        synchronized (this.b) {
            ze3 ze3Var = this.j;
            if (ze3Var != null) {
                throw ze3Var;
            }
            alf.f(bf3Var == this.i);
            this.c.addLast(bf3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(bf3 bf3Var, boolean z) {
        bf3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = bf3Var;
        i5b i5bVar = this.q;
        Executor executor = this.o;
        if (!z || i5bVar == null || executor == null) {
            return;
        }
        executor.execute(i5bVar);
    }

    public final void o(df3 df3Var) {
        synchronized (this.b) {
            df3Var.clear();
            df3[] df3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            df3VarArr[i] = df3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [i5b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [i5b] */
    public final void p(final ve3 ve3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: i5b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ve3 ve3Var2 = ve3Var;
                    switch (b2) {
                        case 0:
                            ve3Var2.a();
                            break;
                        default:
                            ve3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: i5b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ve3 ve3Var2 = ve3Var;
                    switch (b22) {
                        case 0:
                            ve3Var2.a();
                            break;
                        default:
                            ve3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        bf3[] bf3VarArr = this.e;
        alf.q(i2 == bf3VarArr.length);
        for (bf3 bf3Var : bf3VarArr) {
            bf3Var.b(i);
        }
    }

    @Override // we3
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
