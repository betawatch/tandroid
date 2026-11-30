// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class rpa implements z93 {
    public final te4 a;
    public final ea3[] e;
    public final ga3[] f;
    public int g;
    public int h;
    public ea3 i;
    public ca3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public qpa p;
    public qpa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public rpa(ea3[] ea3VarArr, ga3[] ga3VarArr) {
        this.e = ea3VarArr;
        this.g = ea3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ga3VarArr;
        this.h = ga3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        te4 te4Var = new te4(this);
        this.a = te4Var;
        te4Var.start();
    }

    @Override // z93
    public final void a(long j) {
        synchronized (this.b) {
            u0f.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // z93
    public final Object d() {
        ea3 ea3Var;
        synchronized (this.b) {
            ca3 ca3Var = this.j;
            if (ca3Var != null) {
                throw ca3Var;
            }
            u0f.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                ea3Var = null;
            } else {
                ea3[] ea3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ea3Var = ea3VarArr[i2];
            }
            this.i = ea3Var;
        }
        return ea3Var;
    }

    public ea3 f() {
        return new ea3(1, 0);
    }

    @Override // z93
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ea3 ea3Var = this.i;
            if (ea3Var != null) {
                n(ea3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ea3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ga3) this.d.removeFirst()).release();
            }
        }
    }

    public ga3 g() {
        return new SimpleDecoderOutputBuffer(new yu3(this, (byte) 16));
    }

    public ca3 h(Throwable th) {
        return new io5("Unexpected decode error", th);
    }

    public abstract ca3 i(ea3 ea3Var, ga3 ga3Var, boolean z);

    public final boolean j() {
        ca3 h;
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
            ea3 ea3Var = (ea3) this.c.removeFirst();
            ga3[] ga3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ga3 ga3Var = ga3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ea3Var.isEndOfStream()) {
                ga3Var.addFlag(4);
            } else {
                ga3Var.timeUs = ea3Var.e;
                if (ea3Var.isFirstSample()) {
                    ga3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ea3Var.e)) {
                    ga3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ea3Var, ga3Var, z);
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
                    ga3Var.release();
                } else {
                    boolean z2 = ga3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ga3Var.release();
                    } else {
                        ga3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ga3Var);
                        qpa qpaVar = this.p;
                        Executor executor = this.o;
                        if (qpaVar != null && executor != null) {
                            executor.execute(qpaVar);
                        }
                    }
                }
                n(ea3Var, true);
            }
            return true;
        }
    }

    @Override // z93
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ga3 c() {
        synchronized (this.b) {
            ca3 ca3Var = this.j;
            if (ca3Var != null) {
                throw ca3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ga3) this.d.removeFirst();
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

    @Override // z93
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ea3 ea3Var) {
        synchronized (this.b) {
            ca3 ca3Var = this.j;
            if (ca3Var != null) {
                throw ca3Var;
            }
            u0f.f(ea3Var == this.i);
            this.c.addLast(ea3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ea3 ea3Var, boolean z) {
        ea3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ea3Var;
        qpa qpaVar = this.q;
        Executor executor = this.o;
        if (!z || qpaVar == null || executor == null) {
            return;
        }
        executor.execute(qpaVar);
    }

    public final void o(ga3 ga3Var) {
        synchronized (this.b) {
            ga3Var.clear();
            ga3[] ga3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ga3VarArr[i] = ga3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [qpa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [qpa] */
    public final void p(final y93 y93Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: qpa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    y93 y93Var2 = y93Var;
                    switch (b2) {
                        case 0:
                            y93Var2.a();
                            break;
                        default:
                            y93Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: qpa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    y93 y93Var2 = y93Var;
                    switch (b22) {
                        case 0:
                            y93Var2.a();
                            break;
                        default:
                            y93Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ea3[] ea3VarArr = this.e;
        u0f.p(i2 == ea3VarArr.length);
        for (ea3 ea3Var : ea3VarArr) {
            ea3Var.c(i);
        }
    }

    @Override // z93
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
