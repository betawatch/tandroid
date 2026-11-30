// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fe1 implements gib {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public de1 d;
    public long e;
    public long f;
    public long g;

    public fe1() {
        byte b = 0;
        for (int i = 0; i < 10; i++) {
            this.a.add(new de1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ce1 ce1Var = new ce1(this, b);
            ee1 ee1Var = new ee1();
            ee1Var.c = ce1Var;
            arrayDeque.add(ee1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // z93
    public final void a(long j) {
        this.g = j;
    }

    @Override // gib
    public final void b(long j) {
        this.e = j;
    }

    @Override // z93
    public final Object d() {
        u0f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        de1 de1Var = (de1) arrayDeque.pollFirst();
        this.d = de1Var;
        return de1Var;
    }

    @Override // z93
    public final void e(Object obj) {
        lib libVar = (lib) obj;
        u0f.f(libVar == this.d);
        de1 de1Var = (de1) libVar;
        if (!de1Var.isEndOfStream()) {
            long j = de1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    de1Var.clear();
                    this.a.add(de1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        de1Var.s = j3;
        this.c.add(de1Var);
        this.d = null;
    }

    public abstract o15 f();

    @Override // z93
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (isEmpty) {
                break;
            }
            de1 de1Var = (de1) arrayDeque2.poll();
            String str = egc.a;
            de1Var.clear();
            arrayDeque.add(de1Var);
        }
        de1 de1Var2 = this.d;
        if (de1Var2 != null) {
            de1Var2.clear();
            arrayDeque.add(de1Var2);
            this.d = null;
        }
    }

    public abstract void g(de1 de1Var);

    @Override // z93
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public mib c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            de1 de1Var = (de1) arrayDeque2.peek();
            String str = egc.a;
            if (de1Var.e > this.e) {
                return null;
            }
            de1 de1Var2 = (de1) arrayDeque2.poll();
            boolean isEndOfStream = de1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                mib mibVar = (mib) arrayDeque.pollFirst();
                mibVar.addFlag(4);
                de1Var2.clear();
                arrayDeque3.add(de1Var2);
                return mibVar;
            }
            g(de1Var2);
            if (i()) {
                o15 f = f();
                mib mibVar2 = (mib) arrayDeque.pollFirst();
                long j = de1Var2.e;
                mibVar2.timeUs = j;
                mibVar2.a = f;
                mibVar2.b = j;
                de1Var2.clear();
                arrayDeque3.add(de1Var2);
                return mibVar2;
            }
            de1Var2.clear();
            arrayDeque3.add(de1Var2);
        }
    }

    public abstract boolean i();

    @Override // z93
    public void release() {
    }
}
