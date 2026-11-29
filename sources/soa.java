// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class soa implements va3 {
    public final ue4 a;
    public final ab3[] e;
    public final cb3[] f;
    public int g;
    public int h;
    public ab3 i;
    public ya3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public roa p;
    public roa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public soa(ab3[] ab3VarArr, cb3[] cb3VarArr) {
        this.e = ab3VarArr;
        this.g = ab3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = cb3VarArr;
        this.h = cb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ue4 ue4Var = new ue4(this);
        this.a = ue4Var;
        ue4Var.start();
    }

    @Override // va3
    public final void a(long j) {
        synchronized (this.b) {
            kze.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // va3
    public final Object d() {
        ab3 ab3Var;
        synchronized (this.b) {
            ya3 ya3Var = this.j;
            if (ya3Var != null) {
                throw ya3Var;
            }
            kze.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                ab3Var = null;
            } else {
                ab3[] ab3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ab3Var = ab3VarArr[i2];
            }
            this.i = ab3Var;
        }
        return ab3Var;
    }

    public ab3 f() {
        return new ab3(1, 0);
    }

    @Override // va3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ab3 ab3Var = this.i;
            if (ab3Var != null) {
                n(ab3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ab3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((cb3) this.d.removeFirst()).release();
            }
        }
    }

    public cb3 g() {
        return new SimpleDecoderOutputBuffer(new ks3(this, (byte) 20));
    }

    public ya3 h(Throwable th) {
        return new zn5("Unexpected decode error", th);
    }

    public abstract ya3 i(ab3 ab3Var, cb3 cb3Var, boolean z);

    public final boolean j() {
        ya3 h;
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
            ab3 ab3Var = (ab3) this.c.removeFirst();
            cb3[] cb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            cb3 cb3Var = cb3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ab3Var.isEndOfStream()) {
                cb3Var.addFlag(4);
            } else {
                cb3Var.timeUs = ab3Var.e;
                if (ab3Var.isFirstSample()) {
                    cb3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ab3Var.e)) {
                    cb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ab3Var, cb3Var, z);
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
                    cb3Var.release();
                } else {
                    boolean z2 = cb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        cb3Var.release();
                    } else {
                        cb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(cb3Var);
                        roa roaVar = this.p;
                        Executor executor = this.o;
                        if (roaVar != null && executor != null) {
                            executor.execute(roaVar);
                        }
                    }
                }
                n(ab3Var, true);
            }
            return true;
        }
    }

    @Override // va3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final cb3 c() {
        synchronized (this.b) {
            ya3 ya3Var = this.j;
            if (ya3Var != null) {
                throw ya3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (cb3) this.d.removeFirst();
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

    @Override // va3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ab3 ab3Var) {
        synchronized (this.b) {
            ya3 ya3Var = this.j;
            if (ya3Var != null) {
                throw ya3Var;
            }
            kze.f(ab3Var == this.i);
            this.c.addLast(ab3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ab3 ab3Var, boolean z) {
        ab3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ab3Var;
        roa roaVar = this.q;
        Executor executor = this.o;
        if (!z || roaVar == null || executor == null) {
            return;
        }
        executor.execute(roaVar);
    }

    public final void o(cb3 cb3Var) {
        synchronized (this.b) {
            cb3Var.clear();
            cb3[] cb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            cb3VarArr[i] = cb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [roa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [roa] */
    public final void p(final ua3 ua3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: roa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ua3 ua3Var2 = ua3Var;
                    switch (b2) {
                        case 0:
                            ua3Var2.a();
                            break;
                        default:
                            ua3Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: roa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ua3 ua3Var2 = ua3Var;
                    switch (b22) {
                        case 0:
                            ua3Var2.a();
                            break;
                        default:
                            ua3Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ab3[] ab3VarArr = this.e;
        kze.p(i2 == ab3VarArr.length);
        for (ab3 ab3Var : ab3VarArr) {
            ab3Var.c(i);
        }
    }

    @Override // va3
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
