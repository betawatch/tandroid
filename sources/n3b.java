// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class n3b implements sd3 {
    public final gl4 a;
    public final xd3[] e;
    public final zd3[] f;
    public int g;
    public int h;
    public xd3 i;
    public vd3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public m3b p;
    public m3b q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public n3b(xd3[] xd3VarArr, zd3[] zd3VarArr) {
        this.e = xd3VarArr;
        this.g = xd3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = zd3VarArr;
        this.h = zd3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        gl4 gl4Var = new gl4(this);
        this.a = gl4Var;
        gl4Var.start();
    }

    @Override // sd3
    public final void a(long j) {
        synchronized (this.b) {
            nif.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // sd3
    public final Object d() {
        xd3 xd3Var;
        synchronized (this.b) {
            vd3 vd3Var = this.j;
            if (vd3Var != null) {
                throw vd3Var;
            }
            nif.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                xd3Var = null;
            } else {
                xd3[] xd3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                xd3Var = xd3VarArr[i2];
            }
            this.i = xd3Var;
        }
        return xd3Var;
    }

    public xd3 f() {
        return new xd3(1, 0);
    }

    @Override // sd3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            xd3 xd3Var = this.i;
            if (xd3Var != null) {
                n(xd3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((xd3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((zd3) this.d.removeFirst()).release();
            }
        }
    }

    public zd3 g() {
        return new SimpleDecoderOutputBuffer(new b04((Object) this, (byte) 17));
    }

    public vd3 h(Throwable th) {
        return new mx5("Unexpected decode error", th);
    }

    public abstract vd3 i(xd3 xd3Var, zd3 zd3Var, boolean z);

    public final boolean j() {
        vd3 h;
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
            xd3 xd3Var = (xd3) this.c.removeFirst();
            zd3[] zd3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            zd3 zd3Var = zd3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (xd3Var.isEndOfStream()) {
                zd3Var.addFlag(4);
            } else {
                zd3Var.timeUs = xd3Var.e;
                if (xd3Var.isFirstSample()) {
                    zd3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(xd3Var.e)) {
                    zd3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(xd3Var, zd3Var, z);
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
                    zd3Var.release();
                } else {
                    boolean z2 = zd3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        zd3Var.release();
                    } else {
                        zd3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(zd3Var);
                        m3b m3bVar = this.p;
                        Executor executor = this.o;
                        if (m3bVar != null && executor != null) {
                            executor.execute(m3bVar);
                        }
                    }
                }
                n(xd3Var, true);
            }
            return true;
        }
    }

    @Override // sd3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final zd3 c() {
        synchronized (this.b) {
            vd3 vd3Var = this.j;
            if (vd3Var != null) {
                throw vd3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (zd3) this.d.removeFirst();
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

    @Override // sd3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(xd3 xd3Var) {
        synchronized (this.b) {
            vd3 vd3Var = this.j;
            if (vd3Var != null) {
                throw vd3Var;
            }
            nif.f(xd3Var == this.i);
            this.c.addLast(xd3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(xd3 xd3Var, boolean z) {
        xd3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = xd3Var;
        m3b m3bVar = this.q;
        Executor executor = this.o;
        if (!z || m3bVar == null || executor == null) {
            return;
        }
        executor.execute(m3bVar);
    }

    public final void o(zd3 zd3Var) {
        synchronized (this.b) {
            zd3Var.clear();
            zd3[] zd3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            zd3VarArr[i] = zd3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [m3b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [m3b] */
    public final void p(final rd3 rd3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: m3b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    rd3 rd3Var2 = rd3Var;
                    switch (b2) {
                        case 0:
                            rd3Var2.a();
                            break;
                        default:
                            rd3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: m3b
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    rd3 rd3Var2 = rd3Var;
                    switch (b22) {
                        case 0:
                            rd3Var2.a();
                            break;
                        default:
                            rd3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        xd3[] xd3VarArr = this.e;
        nif.q(i2 == xd3VarArr.length);
        for (xd3 xd3Var : xd3VarArr) {
            xd3Var.c(i);
        }
    }

    @Override // sd3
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
