// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class koa implements w93 {
    public final ne4 a;
    public final ba3[] e;
    public final da3[] f;
    public int g;
    public int h;
    public ba3 i;
    public z93 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public joa p;
    public joa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public koa(ba3[] ba3VarArr, da3[] da3VarArr) {
        this.e = ba3VarArr;
        this.g = ba3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = da3VarArr;
        this.h = da3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ne4 ne4Var = new ne4(this);
        this.a = ne4Var;
        ne4Var.start();
    }

    @Override // w93
    public final void a(long j) {
        synchronized (this.b) {
            yye.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // w93
    public final Object d() {
        ba3 ba3Var;
        synchronized (this.b) {
            z93 z93Var = this.j;
            if (z93Var != null) {
                throw z93Var;
            }
            yye.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                ba3Var = null;
            } else {
                ba3[] ba3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ba3Var = ba3VarArr[i2];
            }
            this.i = ba3Var;
        }
        return ba3Var;
    }

    public ba3 f() {
        return new ba3(1, 0);
    }

    @Override // w93
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ba3 ba3Var = this.i;
            if (ba3Var != null) {
                n(ba3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ba3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((da3) this.d.removeFirst()).release();
            }
        }
    }

    public da3 g() {
        return new SimpleDecoderOutputBuffer(new ou3(this, (byte) 17));
    }

    public z93 h(Throwable th) {
        return new en5("Unexpected decode error", th);
    }

    public abstract z93 i(ba3 ba3Var, da3 da3Var, boolean z);

    public final boolean j() {
        z93 h;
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
            ba3 ba3Var = (ba3) this.c.removeFirst();
            da3[] da3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            da3 da3Var = da3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ba3Var.isEndOfStream()) {
                da3Var.addFlag(4);
            } else {
                da3Var.timeUs = ba3Var.e;
                if (ba3Var.isFirstSample()) {
                    da3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ba3Var.e)) {
                    da3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ba3Var, da3Var, z);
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
                    da3Var.release();
                } else {
                    boolean z2 = da3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        da3Var.release();
                    } else {
                        da3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(da3Var);
                        joa joaVar = this.p;
                        Executor executor = this.o;
                        if (joaVar != null && executor != null) {
                            executor.execute(joaVar);
                        }
                    }
                }
                n(ba3Var, true);
            }
            return true;
        }
    }

    @Override // w93
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final da3 c() {
        synchronized (this.b) {
            z93 z93Var = this.j;
            if (z93Var != null) {
                throw z93Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (da3) this.d.removeFirst();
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

    @Override // w93
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ba3 ba3Var) {
        synchronized (this.b) {
            z93 z93Var = this.j;
            if (z93Var != null) {
                throw z93Var;
            }
            yye.f(ba3Var == this.i);
            this.c.addLast(ba3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ba3 ba3Var, boolean z) {
        ba3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ba3Var;
        joa joaVar = this.q;
        Executor executor = this.o;
        if (!z || joaVar == null || executor == null) {
            return;
        }
        executor.execute(joaVar);
    }

    public final void o(da3 da3Var) {
        synchronized (this.b) {
            da3Var.clear();
            da3[] da3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            da3VarArr[i] = da3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [joa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [joa] */
    public final void p(final v93 v93Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: joa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    v93 v93Var2 = v93Var;
                    switch (b2) {
                        case 0:
                            v93Var2.a();
                            break;
                        default:
                            v93Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: joa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    v93 v93Var2 = v93Var;
                    switch (b22) {
                        case 0:
                            v93Var2.a();
                            break;
                        default:
                            v93Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ba3[] ba3VarArr = this.e;
        yye.p(i2 == ba3VarArr.length);
        for (ba3 ba3Var : ba3VarArr) {
            ba3Var.c(i);
        }
    }

    @Override // w93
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
