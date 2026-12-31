// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class epa implements da3 {
    public final hg4 a;
    public final ia3[] e;
    public final ka3[] f;
    public int g;
    public int h;
    public ia3 i;
    public ga3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public dpa p;
    public dpa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public epa(ia3[] ia3VarArr, ka3[] ka3VarArr) {
        this.e = ia3VarArr;
        this.g = ia3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ka3VarArr;
        this.h = ka3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        hg4 hg4Var = new hg4(this);
        this.a = hg4Var;
        hg4Var.start();
    }

    @Override // da3
    public final void a(long j) {
        synchronized (this.b) {
            a7i.q(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // da3
    public final Object d() {
        ia3 ia3Var;
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var != null) {
                throw ga3Var;
            }
            a7i.q(this.i == null);
            int i = this.g;
            if (i == 0) {
                ia3Var = null;
            } else {
                ia3[] ia3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ia3Var = ia3VarArr[i2];
            }
            this.i = ia3Var;
        }
        return ia3Var;
    }

    public ia3 f() {
        return new ia3(1, 0);
    }

    @Override // da3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ia3 ia3Var = this.i;
            if (ia3Var != null) {
                n(ia3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ia3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ka3) this.d.removeFirst()).release();
            }
        }
    }

    public ka3 g() {
        return new SimpleDecoderOutputBuffer(new et3((Object) this, (byte) 20));
    }

    public ga3 h(Throwable th) {
        return new qp5("Unexpected decode error", th);
    }

    public abstract ga3 i(ia3 ia3Var, ka3 ka3Var, boolean z);

    public final boolean j() {
        ga3 h;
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
            ia3 ia3Var = (ia3) this.c.removeFirst();
            ka3[] ka3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ka3 ka3Var = ka3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ia3Var.isEndOfStream()) {
                ka3Var.addFlag(4);
            } else {
                ka3Var.timeUs = ia3Var.e;
                if (ia3Var.isFirstSample()) {
                    ka3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ia3Var.e)) {
                    ka3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ia3Var, ka3Var, z);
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
                    ka3Var.release();
                } else {
                    boolean z2 = ka3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ka3Var.release();
                    } else {
                        ka3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ka3Var);
                        dpa dpaVar = this.p;
                        Executor executor = this.o;
                        if (dpaVar != null && executor != null) {
                            executor.execute(dpaVar);
                        }
                    }
                }
                n(ia3Var, true);
            }
            return true;
        }
    }

    @Override // da3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ka3 c() {
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var != null) {
                throw ga3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ka3) this.d.removeFirst();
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

    @Override // da3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ia3 ia3Var) {
        synchronized (this.b) {
            ga3 ga3Var = this.j;
            if (ga3Var != null) {
                throw ga3Var;
            }
            a7i.f(ia3Var == this.i);
            this.c.addLast(ia3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ia3 ia3Var, boolean z) {
        ia3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ia3Var;
        dpa dpaVar = this.q;
        Executor executor = this.o;
        if (!z || dpaVar == null || executor == null) {
            return;
        }
        executor.execute(dpaVar);
    }

    public final void o(ka3 ka3Var) {
        synchronized (this.b) {
            ka3Var.clear();
            ka3[] ka3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ka3VarArr[i] = ka3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [dpa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [dpa] */
    public final void p(final ca3 ca3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: dpa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ca3 ca3Var2 = ca3Var;
                    switch (b2) {
                        case 0:
                            ca3Var2.a();
                            break;
                        default:
                            ca3Var2.c();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: dpa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    ca3 ca3Var2 = ca3Var;
                    switch (b22) {
                        case 0:
                            ca3Var2.a();
                            break;
                        default:
                            ca3Var2.c();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ia3[] ia3VarArr = this.e;
        a7i.q(i2 == ia3VarArr.length);
        for (ia3 ia3Var : ia3VarArr) {
            ia3Var.b(i);
        }
    }

    @Override // da3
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
