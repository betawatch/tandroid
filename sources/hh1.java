// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hh1 implements qyb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public fh1 d;
    public long e;
    public long f;
    public long g;

    public hh1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new fh1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            af1 af1Var = new af1((Object) this, (byte) 3);
            gh1 gh1Var = new gh1();
            gh1Var.c = af1Var;
            arrayDeque.add(gh1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // we3
    public final void a(long j) {
        this.g = j;
    }

    @Override // qyb
    public final void b(long j) {
        this.e = j;
    }

    @Override // we3
    public final Object d() {
        alf.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        fh1 fh1Var = (fh1) arrayDeque.pollFirst();
        this.d = fh1Var;
        return fh1Var;
    }

    @Override // we3
    public final void e(Object obj) {
        vyb vybVar = (vyb) obj;
        alf.f(vybVar == this.d);
        fh1 fh1Var = (fh1) vybVar;
        if (!fh1Var.isEndOfStream()) {
            long j = fh1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    fh1Var.clear();
                    this.a.add(fh1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        fh1Var.s = j3;
        this.c.add(fh1Var);
        this.d = null;
    }

    public abstract qb5 f();

    @Override // we3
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
            fh1 fh1Var = (fh1) arrayDeque2.poll();
            String str = ayc.a;
            fh1Var.clear();
            arrayDeque.add(fh1Var);
        }
        fh1 fh1Var2 = this.d;
        if (fh1Var2 != null) {
            fh1Var2.clear();
            arrayDeque.add(fh1Var2);
            this.d = null;
        }
    }

    public abstract void g(fh1 fh1Var);

    @Override // we3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public wyb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            fh1 fh1Var = (fh1) arrayDeque2.peek();
            String str = ayc.a;
            if (fh1Var.e > this.e) {
                return null;
            }
            fh1 fh1Var2 = (fh1) arrayDeque2.poll();
            boolean isEndOfStream = fh1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                wyb wybVar = (wyb) arrayDeque.pollFirst();
                wybVar.addFlag(4);
                fh1Var2.clear();
                arrayDeque3.add(fh1Var2);
                return wybVar;
            }
            g(fh1Var2);
            if (i()) {
                qb5 f = f();
                wyb wybVar2 = (wyb) arrayDeque.pollFirst();
                long j = fh1Var2.e;
                wybVar2.timeUs = j;
                wybVar2.a = f;
                wybVar2.b = j;
                fh1Var2.clear();
                arrayDeque3.add(fh1Var2);
                return wybVar2;
            }
            fh1Var2.clear();
            arrayDeque3.add(fh1Var2);
        }
    }

    public abstract boolean i();

    @Override // we3
    public void release() {
    }
}
