// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class c5b implements oe3 {
    public final dm4 a;
    public final te3[] e;
    public final ve3[] f;
    public int g;
    public int h;
    public te3 i;
    public re3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public b5b p;
    public b5b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public c5b(te3[] te3VarArr, ve3[] ve3VarArr) {
        this.e = te3VarArr;
        this.g = te3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ve3VarArr;
        this.h = ve3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        dm4 dm4Var = new dm4(this);
        this.a = dm4Var;
        dm4Var.start();
    }

    @Override // oe3
    public final void a(long j) {
        synchronized (this.b) {
            i4h.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // oe3
    public final Object d() {
        te3 te3Var;
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var != null) {
                throw re3Var;
            }
            i4h.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                te3Var = null;
            } else {
                te3[] te3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                te3Var = te3VarArr[i2];
            }
            this.i = te3Var;
        }
        return te3Var;
    }

    public te3 f() {
        return new te3(1, 0);
    }

    @Override // oe3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            te3 te3Var = this.i;
            if (te3Var != null) {
                n(te3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((te3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ve3) this.d.removeFirst()).release();
            }
        }
    }

    public ve3 g() {
        return new SimpleDecoderOutputBuffer(new ux3((Object) this, (byte) 20));
    }

    public re3 h(Throwable th) {
        return new ky5("Unexpected decode error", th);
    }

    public abstract re3 i(te3 te3Var, ve3 ve3Var, boolean z);

    public final boolean j() {
        re3 h;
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
            te3 te3Var = (te3) this.c.removeFirst();
            ve3[] ve3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ve3 ve3Var = ve3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (te3Var.isEndOfStream()) {
                ve3Var.addFlag(4);
            } else {
                ve3Var.timeUs = te3Var.e;
                if (te3Var.isFirstSample()) {
                    ve3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(te3Var.e)) {
                    ve3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(te3Var, ve3Var, z);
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
                    ve3Var.release();
                } else {
                    boolean z2 = ve3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ve3Var.release();
                    } else {
                        ve3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ve3Var);
                        b5b b5bVar = this.p;
                        Executor executor = this.o;
                        if (b5bVar != null && executor != null) {
                            executor.execute(b5bVar);
                        }
                    }
                }
                n(te3Var, true);
            }
            return true;
        }
    }

    @Override // oe3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ve3 c() {
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var != null) {
                throw re3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ve3) this.d.removeFirst();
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

    @Override // oe3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(te3 te3Var) {
        synchronized (this.b) {
            re3 re3Var = this.j;
            if (re3Var != null) {
                throw re3Var;
            }
            i4h.f(te3Var == this.i);
            this.c.addLast(te3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(te3 te3Var, boolean z) {
        te3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = te3Var;
        b5b b5bVar = this.q;
        Executor executor = this.o;
        if (!z || b5bVar == null || executor == null) {
            return;
        }
        executor.execute(b5bVar);
    }

    public final void o(ve3 ve3Var) {
        synchronized (this.b) {
            ve3Var.clear();
            ve3[] ve3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ve3VarArr[i] = ve3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [b5b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [b5b] */
    public final void p(final ne3 ne3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: b5b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ne3 ne3Var2 = ne3Var;
                    switch (b2) {
                        case 0:
                            ne3Var2.b();
                            break;
                        default:
                            ne3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: b5b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ne3 ne3Var2 = ne3Var;
                    switch (b22) {
                        case 0:
                            ne3Var2.b();
                            break;
                        default:
                            ne3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        te3[] te3VarArr = this.e;
        i4h.q(i2 == te3VarArr.length);
        for (te3 te3Var : te3VarArr) {
            te3Var.b(i);
        }
    }

    @Override // oe3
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
