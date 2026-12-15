// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class sva implements ic3 {
    public final rh4 a;
    public final nc3[] e;
    public final pc3[] f;
    public int g;
    public int h;
    public nc3 i;
    public lc3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public rva p;
    public rva q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public sva(nc3[] nc3VarArr, pc3[] pc3VarArr) {
        this.e = nc3VarArr;
        this.g = nc3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = pc3VarArr;
        this.h = pc3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        rh4 rh4Var = new rh4(this);
        this.a = rh4Var;
        rh4Var.start();
    }

    @Override // ic3
    public final void a(long j) {
        synchronized (this.b) {
            o7f.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // ic3
    public final Object d() {
        nc3 nc3Var;
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var != null) {
                throw lc3Var;
            }
            o7f.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                nc3Var = null;
            } else {
                nc3[] nc3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                nc3Var = nc3VarArr[i2];
            }
            this.i = nc3Var;
        }
        return nc3Var;
    }

    public nc3 f() {
        return new nc3(1, 0);
    }

    @Override // ic3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            nc3 nc3Var = this.i;
            if (nc3Var != null) {
                n(nc3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((nc3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((pc3) this.d.removeFirst()).release();
            }
        }
    }

    public pc3 g() {
        return new SimpleDecoderOutputBuffer(new hx3(this, (byte) 17));
    }

    public lc3 h(Throwable th) {
        return new rs5("Unexpected decode error", th);
    }

    public abstract lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z);

    public final boolean j() {
        lc3 h;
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
            nc3 nc3Var = (nc3) this.c.removeFirst();
            pc3[] pc3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            pc3 pc3Var = pc3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (nc3Var.isEndOfStream()) {
                pc3Var.addFlag(4);
            } else {
                pc3Var.timeUs = nc3Var.e;
                if (nc3Var.isFirstSample()) {
                    pc3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(nc3Var.e)) {
                    pc3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(nc3Var, pc3Var, z);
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
                    pc3Var.release();
                } else {
                    boolean z2 = pc3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        pc3Var.release();
                    } else {
                        pc3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(pc3Var);
                        rva rvaVar = this.p;
                        Executor executor = this.o;
                        if (rvaVar != null && executor != null) {
                            executor.execute(rvaVar);
                        }
                    }
                }
                n(nc3Var, true);
            }
            return true;
        }
    }

    @Override // ic3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final pc3 c() {
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var != null) {
                throw lc3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (pc3) this.d.removeFirst();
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

    @Override // ic3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(nc3 nc3Var) {
        synchronized (this.b) {
            lc3 lc3Var = this.j;
            if (lc3Var != null) {
                throw lc3Var;
            }
            o7f.f(nc3Var == this.i);
            this.c.addLast(nc3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(nc3 nc3Var, boolean z) {
        nc3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = nc3Var;
        rva rvaVar = this.q;
        Executor executor = this.o;
        if (!z || rvaVar == null || executor == null) {
            return;
        }
        executor.execute(rvaVar);
    }

    public final void o(pc3 pc3Var) {
        synchronized (this.b) {
            pc3Var.clear();
            pc3[] pc3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            pc3VarArr[i] = pc3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [rva] */
    /* JADX WARN: Type inference failed for: r4v2, types: [rva] */
    public final void p(final hc3 hc3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: rva
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    hc3 hc3Var2 = hc3Var;
                    switch (b2) {
                        case 0:
                            hc3Var2.a();
                            break;
                        default:
                            hc3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: rva
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    hc3 hc3Var2 = hc3Var;
                    switch (b22) {
                        case 0:
                            hc3Var2.a();
                            break;
                        default:
                            hc3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        nc3[] nc3VarArr = this.e;
        o7f.p(i2 == nc3VarArr.length);
        for (nc3 nc3Var : nc3VarArr) {
            nc3Var.c(i);
        }
    }

    @Override // ic3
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
