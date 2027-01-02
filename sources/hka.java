// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hka implements y83 {
    public final oe4 a;
    public final d93[] e;
    public final f93[] f;
    public int g;
    public int h;
    public d93 i;
    public b93 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public gka p;
    public gka q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public hka(d93[] d93VarArr, f93[] f93VarArr) {
        this.e = d93VarArr;
        this.g = d93VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = f93VarArr;
        this.h = f93VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        oe4 oe4Var = new oe4(this);
        this.a = oe4Var;
        oe4Var.start();
    }

    @Override // y83
    public final void a(long j) {
        synchronized (this.b) {
            d7i.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // y83
    public final Object d() {
        d93 d93Var;
        synchronized (this.b) {
            b93 b93Var = this.j;
            if (b93Var != null) {
                throw b93Var;
            }
            d7i.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                d93Var = null;
            } else {
                d93[] d93VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                d93Var = d93VarArr[i2];
            }
            this.i = d93Var;
        }
        return d93Var;
    }

    public d93 f() {
        return new d93(1, 0);
    }

    @Override // y83
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            d93 d93Var = this.i;
            if (d93Var != null) {
                n(d93Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((d93) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((f93) this.d.removeFirst()).release();
            }
        }
    }

    public f93 g() {
        return new SimpleDecoderOutputBuffer(new ur3((Object) this, (byte) 20));
    }

    public b93 h(Throwable th) {
        return new sn5("Unexpected decode error", th);
    }

    public abstract b93 i(d93 d93Var, f93 f93Var, boolean z);

    public final boolean j() {
        b93 h;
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
            d93 d93Var = (d93) this.c.removeFirst();
            f93[] f93VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            f93 f93Var = f93VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (d93Var.isEndOfStream()) {
                f93Var.addFlag(4);
            } else {
                f93Var.timeUs = d93Var.e;
                if (d93Var.isFirstSample()) {
                    f93Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(d93Var.e)) {
                    f93Var.shouldBeSkipped = true;
                }
                try {
                    h = i(d93Var, f93Var, z);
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
                    f93Var.release();
                } else {
                    boolean z2 = f93Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        f93Var.release();
                    } else {
                        f93Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(f93Var);
                        gka gkaVar = this.p;
                        Executor executor = this.o;
                        if (gkaVar != null && executor != null) {
                            executor.execute(gkaVar);
                        }
                    }
                }
                n(d93Var, true);
            }
            return true;
        }
    }

    @Override // y83
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final f93 c() {
        synchronized (this.b) {
            b93 b93Var = this.j;
            if (b93Var != null) {
                throw b93Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (f93) this.d.removeFirst();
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

    @Override // y83
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(d93 d93Var) {
        synchronized (this.b) {
            b93 b93Var = this.j;
            if (b93Var != null) {
                throw b93Var;
            }
            d7i.f(d93Var == this.i);
            this.c.addLast(d93Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(d93 d93Var, boolean z) {
        d93Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = d93Var;
        gka gkaVar = this.q;
        Executor executor = this.o;
        if (!z || gkaVar == null || executor == null) {
            return;
        }
        executor.execute(gkaVar);
    }

    public final void o(f93 f93Var) {
        synchronized (this.b) {
            f93Var.clear();
            f93[] f93VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            f93VarArr[i] = f93Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [gka] */
    /* JADX WARN: Type inference failed for: r4v2, types: [gka] */
    public final void p(final x83 x83Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: gka
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    x83 x83Var2 = x83Var;
                    switch (b2) {
                        case 0:
                            x83Var2.a();
                            break;
                        default:
                            x83Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: gka
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    x83 x83Var2 = x83Var;
                    switch (b22) {
                        case 0:
                            x83Var2.a();
                            break;
                        default:
                            x83Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        d93[] d93VarArr = this.e;
        d7i.q(i2 == d93VarArr.length);
        for (d93 d93Var : d93VarArr) {
            d93Var.c(i);
        }
    }

    @Override // y83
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
