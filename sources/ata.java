// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ata implements mb3 {
    public final ug4 a;
    public final rb3[] e;
    public final tb3[] f;
    public int g;
    public int h;
    public rb3 i;
    public pb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public zsa p;
    public zsa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public ata(rb3[] rb3VarArr, tb3[] tb3VarArr) {
        this.e = rb3VarArr;
        this.g = rb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = tb3VarArr;
        this.h = tb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ug4 ug4Var = new ug4(this);
        this.a = ug4Var;
        ug4Var.start();
    }

    @Override // mb3
    public final void a(long j) {
        synchronized (this.b) {
            q4f.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // mb3
    public final Object d() {
        rb3 rb3Var;
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var != null) {
                throw pb3Var;
            }
            q4f.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                rb3Var = null;
            } else {
                rb3[] rb3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                rb3Var = rb3VarArr[i2];
            }
            this.i = rb3Var;
        }
        return rb3Var;
    }

    public rb3 f() {
        return new rb3(1, 0);
    }

    @Override // mb3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            rb3 rb3Var = this.i;
            if (rb3Var != null) {
                n(rb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((rb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((tb3) this.d.removeFirst()).release();
            }
        }
    }

    public tb3 g() {
        return new SimpleDecoderOutputBuffer(new kw3(this, (byte) 17));
    }

    public pb3 h(Throwable th) {
        return new hq5("Unexpected decode error", th);
    }

    public abstract pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z);

    public final boolean j() {
        pb3 h;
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
            rb3 rb3Var = (rb3) this.c.removeFirst();
            tb3[] tb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            tb3 tb3Var = tb3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (rb3Var.isEndOfStream()) {
                tb3Var.addFlag(4);
            } else {
                tb3Var.timeUs = rb3Var.e;
                if (rb3Var.isFirstSample()) {
                    tb3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(rb3Var.e)) {
                    tb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(rb3Var, tb3Var, z);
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
                    tb3Var.release();
                } else {
                    boolean z2 = tb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        tb3Var.release();
                    } else {
                        tb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(tb3Var);
                        zsa zsaVar = this.p;
                        Executor executor = this.o;
                        if (zsaVar != null && executor != null) {
                            executor.execute(zsaVar);
                        }
                    }
                }
                n(rb3Var, true);
            }
            return true;
        }
    }

    @Override // mb3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final tb3 c() {
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var != null) {
                throw pb3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (tb3) this.d.removeFirst();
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

    @Override // mb3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(rb3 rb3Var) {
        synchronized (this.b) {
            pb3 pb3Var = this.j;
            if (pb3Var != null) {
                throw pb3Var;
            }
            q4f.f(rb3Var == this.i);
            this.c.addLast(rb3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(rb3 rb3Var, boolean z) {
        rb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = rb3Var;
        zsa zsaVar = this.q;
        Executor executor = this.o;
        if (!z || zsaVar == null || executor == null) {
            return;
        }
        executor.execute(zsaVar);
    }

    public final void o(tb3 tb3Var) {
        synchronized (this.b) {
            tb3Var.clear();
            tb3[] tb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            tb3VarArr[i] = tb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [zsa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [zsa] */
    public final void p(final lb3 lb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: zsa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    lb3 lb3Var2 = lb3Var;
                    switch (b2) {
                        case 0:
                            lb3Var2.a();
                            break;
                        default:
                            lb3Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: zsa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    lb3 lb3Var2 = lb3Var;
                    switch (b22) {
                        case 0:
                            lb3Var2.a();
                            break;
                        default:
                            lb3Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        rb3[] rb3VarArr = this.e;
        q4f.p(i2 == rb3VarArr.length);
        for (rb3 rb3Var : rb3VarArr) {
            rb3Var.b(i);
        }
    }

    @Override // mb3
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
