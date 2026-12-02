// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class re1 implements mjb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public pe1 d;
    public long e;
    public long f;
    public long g;

    public re1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new pe1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            fe1 fe1Var = new fe1((Object) this, (byte) 1);
            qe1 qe1Var = new qe1();
            qe1Var.c = fe1Var;
            arrayDeque.add(qe1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // ta3
    public final void a(long j) {
        this.g = j;
    }

    @Override // mjb
    public final void b(long j) {
        this.e = j;
    }

    @Override // ta3
    public final Object d() {
        y1f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        pe1 pe1Var = (pe1) arrayDeque.pollFirst();
        this.d = pe1Var;
        return pe1Var;
    }

    @Override // ta3
    public final void e(Object obj) {
        rjb rjbVar = (rjb) obj;
        y1f.f(rjbVar == this.d);
        pe1 pe1Var = (pe1) rjbVar;
        if (!pe1Var.isEndOfStream()) {
            long j = pe1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    pe1Var.clear();
                    this.a.add(pe1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        pe1Var.s = j3;
        this.c.add(pe1Var);
        this.d = null;
    }

    public abstract l25 f();

    @Override // ta3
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
            pe1 pe1Var = (pe1) arrayDeque2.poll();
            String str = mhc.a;
            pe1Var.clear();
            arrayDeque.add(pe1Var);
        }
        pe1 pe1Var2 = this.d;
        if (pe1Var2 != null) {
            pe1Var2.clear();
            arrayDeque.add(pe1Var2);
            this.d = null;
        }
    }

    public abstract void g(pe1 pe1Var);

    @Override // ta3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public sjb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            pe1 pe1Var = (pe1) arrayDeque2.peek();
            String str = mhc.a;
            if (pe1Var.e > this.e) {
                return null;
            }
            pe1 pe1Var2 = (pe1) arrayDeque2.poll();
            boolean isEndOfStream = pe1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                sjb sjbVar = (sjb) arrayDeque.pollFirst();
                sjbVar.addFlag(4);
                pe1Var2.clear();
                arrayDeque3.add(pe1Var2);
                return sjbVar;
            }
            g(pe1Var2);
            if (i()) {
                l25 f = f();
                sjb sjbVar2 = (sjb) arrayDeque.pollFirst();
                long j = pe1Var2.e;
                sjbVar2.timeUs = j;
                sjbVar2.a = f;
                sjbVar2.b = j;
                pe1Var2.clear();
                arrayDeque3.add(pe1Var2);
                return sjbVar2;
            }
            pe1Var2.clear();
            arrayDeque3.add(pe1Var2);
        }
    }

    public abstract boolean i();

    @Override // ta3
    public void release() {
    }
}
