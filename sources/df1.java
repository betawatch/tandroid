// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class df1 implements jhb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public bf1 d;
    public long e;
    public long f;
    public long g;

    public df1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new bf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            yc1 yc1Var = new yc1((Object) this, (byte) 3);
            cf1 cf1Var = new cf1();
            cf1Var.c = yc1Var;
            arrayDeque.add(cf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // va3
    public final void a(long j) {
        this.g = j;
    }

    @Override // jhb
    public final void b(long j) {
        this.e = j;
    }

    @Override // va3
    public final Object d() {
        kze.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        bf1 bf1Var = (bf1) arrayDeque.pollFirst();
        this.d = bf1Var;
        return bf1Var;
    }

    @Override // va3
    public final void e(Object obj) {
        ohb ohbVar = (ohb) obj;
        kze.f(ohbVar == this.d);
        bf1 bf1Var = (bf1) ohbVar;
        if (!bf1Var.isEndOfStream()) {
            long j = bf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    bf1Var.clear();
                    this.a.add(bf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        bf1Var.s = j3;
        this.c.add(bf1Var);
        this.d = null;
    }

    public abstract p15 f();

    @Override // va3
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
            bf1 bf1Var = (bf1) arrayDeque2.poll();
            String str = ifc.a;
            bf1Var.clear();
            arrayDeque.add(bf1Var);
        }
        bf1 bf1Var2 = this.d;
        if (bf1Var2 != null) {
            bf1Var2.clear();
            arrayDeque.add(bf1Var2);
            this.d = null;
        }
    }

    public abstract void g(bf1 bf1Var);

    @Override // va3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public phb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            bf1 bf1Var = (bf1) arrayDeque2.peek();
            String str = ifc.a;
            if (bf1Var.e > this.e) {
                return null;
            }
            bf1 bf1Var2 = (bf1) arrayDeque2.poll();
            boolean isEndOfStream = bf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                phb phbVar = (phb) arrayDeque.pollFirst();
                phbVar.addFlag(4);
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return phbVar;
            }
            g(bf1Var2);
            if (i()) {
                p15 f = f();
                phb phbVar2 = (phb) arrayDeque.pollFirst();
                long j = bf1Var2.e;
                phbVar2.timeUs = j;
                phbVar2.a = f;
                phbVar2.b = j;
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return phbVar2;
            }
            bf1Var2.clear();
            arrayDeque3.add(bf1Var2);
        }
    }

    public abstract boolean i();

    @Override // va3
    public void release() {
    }
}
