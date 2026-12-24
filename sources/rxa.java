// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class rxa implements dc3 {
    public final oh4 a;
    public final ic3[] e;
    public final kc3[] f;
    public int g;
    public int h;
    public ic3 i;
    public gc3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public qxa p;
    public qxa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public rxa(ic3[] ic3VarArr, kc3[] kc3VarArr) {
        this.e = ic3VarArr;
        this.g = ic3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = kc3VarArr;
        this.h = kc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        oh4 oh4Var = new oh4(this);
        this.a = oh4Var;
        oh4Var.start();
    }

    @Override // dc3
    public final void a(long j) {
        synchronized (this.b) {
            vaf.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // dc3
    public final Object d() {
        ic3 ic3Var;
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var != null) {
                throw gc3Var;
            }
            vaf.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                ic3Var = null;
            } else {
                ic3[] ic3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ic3Var = ic3VarArr[i2];
            }
            this.i = ic3Var;
        }
        return ic3Var;
    }

    public ic3 f() {
        return new ic3(1, 0);
    }

    @Override // dc3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ic3 ic3Var = this.i;
            if (ic3Var != null) {
                n(ic3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ic3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((kc3) this.d.removeFirst()).release();
            }
        }
    }

    public kc3 g() {
        return new SimpleDecoderOutputBuffer(new dx3(this, (byte) 18));
    }

    public gc3 h(Throwable th) {
        return new ct5("Unexpected decode error", th);
    }

    public abstract gc3 i(ic3 ic3Var, kc3 kc3Var, boolean z);

    public final boolean j() {
        gc3 h;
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
            ic3 ic3Var = (ic3) this.c.removeFirst();
            kc3[] kc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            kc3 kc3Var = kc3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ic3Var.isEndOfStream()) {
                kc3Var.addFlag(4);
            } else {
                kc3Var.timeUs = ic3Var.e;
                if (ic3Var.isFirstSample()) {
                    kc3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ic3Var.e)) {
                    kc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ic3Var, kc3Var, z);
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
                    kc3Var.release();
                } else {
                    boolean z2 = kc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        kc3Var.release();
                    } else {
                        kc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(kc3Var);
                        qxa qxaVar = this.p;
                        Executor executor = this.o;
                        if (qxaVar != null && executor != null) {
                            executor.execute(qxaVar);
                        }
                    }
                }
                n(ic3Var, true);
            }
            return true;
        }
    }

    @Override // dc3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final kc3 c() {
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var != null) {
                throw gc3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (kc3) this.d.removeFirst();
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

    @Override // dc3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ic3 ic3Var) {
        synchronized (this.b) {
            gc3 gc3Var = this.j;
            if (gc3Var != null) {
                throw gc3Var;
            }
            vaf.f(ic3Var == this.i);
            this.c.addLast(ic3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ic3 ic3Var, boolean z) {
        ic3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ic3Var;
        qxa qxaVar = this.q;
        Executor executor = this.o;
        if (!z || qxaVar == null || executor == null) {
            return;
        }
        executor.execute(qxaVar);
    }

    public final void o(kc3 kc3Var) {
        synchronized (this.b) {
            kc3Var.clear();
            kc3[] kc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            kc3VarArr[i] = kc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [qxa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [qxa] */
    public final void p(final cc3 cc3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: qxa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    cc3 cc3Var2 = cc3Var;
                    switch (b2) {
                        case 0:
                            cc3Var2.a();
                            break;
                        default:
                            cc3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: qxa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    cc3 cc3Var2 = cc3Var;
                    switch (b22) {
                        case 0:
                            cc3Var2.a();
                            break;
                        default:
                            cc3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ic3[] ic3VarArr = this.e;
        vaf.p(i2 == ic3VarArr.length);
        for (ic3 ic3Var : ic3VarArr) {
            ic3Var.c(i);
        }
    }

    @Override // dc3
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
