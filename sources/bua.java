// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class bua implements rb3 {
    public final ki4 a;
    public final wb3[] e;
    public final yb3[] f;
    public int g;
    public int h;
    public wb3 i;
    public ub3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public aua p;
    public aua q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public bua(wb3[] wb3VarArr, yb3[] yb3VarArr) {
        this.e = wb3VarArr;
        this.g = wb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = yb3VarArr;
        this.h = yb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ki4 ki4Var = new ki4(this);
        this.a = ki4Var;
        ki4Var.start();
    }

    @Override // rb3
    public final void a(long j) {
        synchronized (this.b) {
            evh.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // rb3
    public final Object d() {
        wb3 wb3Var;
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var != null) {
                throw ub3Var;
            }
            evh.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                wb3Var = null;
            } else {
                wb3[] wb3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                wb3Var = wb3VarArr[i2];
            }
            this.i = wb3Var;
        }
        return wb3Var;
    }

    public wb3 f() {
        return new wb3(1, 0);
    }

    @Override // rb3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            wb3 wb3Var = this.i;
            if (wb3Var != null) {
                n(wb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((wb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((yb3) this.d.removeFirst()).release();
            }
        }
    }

    public yb3 g() {
        return new SimpleDecoderOutputBuffer(new tu3((Object) this, (byte) 20));
    }

    public ub3 h(Throwable th) {
        return new vs5("Unexpected decode error", th);
    }

    public abstract ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z);

    public final boolean j() {
        ub3 h;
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
            wb3 wb3Var = (wb3) this.c.removeFirst();
            yb3[] yb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            yb3 yb3Var = yb3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (wb3Var.isEndOfStream()) {
                yb3Var.addFlag(4);
            } else {
                yb3Var.timeUs = wb3Var.e;
                if (wb3Var.isFirstSample()) {
                    yb3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(wb3Var.e)) {
                    yb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(wb3Var, yb3Var, z);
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
                    yb3Var.release();
                } else {
                    boolean z2 = yb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        yb3Var.release();
                    } else {
                        yb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(yb3Var);
                        aua auaVar = this.p;
                        Executor executor = this.o;
                        if (auaVar != null && executor != null) {
                            executor.execute(auaVar);
                        }
                    }
                }
                n(wb3Var, true);
            }
            return true;
        }
    }

    @Override // rb3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final yb3 c() {
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var != null) {
                throw ub3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (yb3) this.d.removeFirst();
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

    @Override // rb3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(wb3 wb3Var) {
        synchronized (this.b) {
            ub3 ub3Var = this.j;
            if (ub3Var != null) {
                throw ub3Var;
            }
            evh.f(wb3Var == this.i);
            this.c.addLast(wb3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(wb3 wb3Var, boolean z) {
        wb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = wb3Var;
        aua auaVar = this.q;
        Executor executor = this.o;
        if (!z || auaVar == null || executor == null) {
            return;
        }
        executor.execute(auaVar);
    }

    public final void o(yb3 yb3Var) {
        synchronized (this.b) {
            yb3Var.clear();
            yb3[] yb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            yb3VarArr[i] = yb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [aua] */
    /* JADX WARN: Type inference failed for: r4v2, types: [aua] */
    public final void p(final qb3 qb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: aua
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    qb3 qb3Var2 = qb3Var;
                    switch (b2) {
                        case 0:
                            qb3Var2.a();
                            break;
                        default:
                            qb3Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: aua
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    qb3 qb3Var2 = qb3Var;
                    switch (b22) {
                        case 0:
                            qb3Var2.a();
                            break;
                        default:
                            qb3Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        wb3[] wb3VarArr = this.e;
        evh.q(i2 == wb3VarArr.length);
        for (wb3 wb3Var : wb3VarArr) {
            wb3Var.b(i);
        }
    }

    @Override // rb3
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
