// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class nf1 implements wqb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public lf1 d;
    public long e;
    public long f;
    public long g;

    public nf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new lf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            bf1 bf1Var = new bf1((Object) this, (byte) 1);
            mf1 mf1Var = new mf1();
            mf1Var.c = bf1Var;
            arrayDeque.add(mf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // dc3
    public final void a(long j) {
        this.g = j;
    }

    @Override // wqb
    public final void b(long j) {
        this.e = j;
    }

    @Override // dc3
    public final Object d() {
        uaf.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        lf1 lf1Var = (lf1) arrayDeque.pollFirst();
        this.d = lf1Var;
        return lf1Var;
    }

    @Override // dc3
    public final void e(Object obj) {
        brb brbVar = (brb) obj;
        uaf.f(brbVar == this.d);
        lf1 lf1Var = (lf1) brbVar;
        if (!lf1Var.isEndOfStream()) {
            long j = lf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    lf1Var.clear();
                    this.a.add(lf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        lf1Var.s = j3;
        this.c.add(lf1Var);
        this.d = null;
    }

    public abstract of1 f();

    @Override // dc3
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
            lf1 lf1Var = (lf1) arrayDeque2.poll();
            String str = spc.a;
            lf1Var.clear();
            arrayDeque.add(lf1Var);
        }
        lf1 lf1Var2 = this.d;
        if (lf1Var2 != null) {
            lf1Var2.clear();
            arrayDeque.add(lf1Var2);
            this.d = null;
        }
    }

    public abstract void g(lf1 lf1Var);

    @Override // dc3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public crb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            lf1 lf1Var = (lf1) arrayDeque2.peek();
            String str = spc.a;
            if (lf1Var.e > this.e) {
                return null;
            }
            lf1 lf1Var2 = (lf1) arrayDeque2.poll();
            boolean isEndOfStream = lf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                crb crbVar = (crb) arrayDeque.pollFirst();
                crbVar.addFlag(4);
                lf1Var2.clear();
                arrayDeque3.add(lf1Var2);
                return crbVar;
            }
            g(lf1Var2);
            if (i()) {
                of1 f = f();
                crb crbVar2 = (crb) arrayDeque.pollFirst();
                long j = lf1Var2.e;
                crbVar2.timeUs = j;
                crbVar2.a = f;
                crbVar2.b = j;
                lf1Var2.clear();
                arrayDeque3.add(lf1Var2);
                return crbVar2;
            }
            lf1Var2.clear();
            arrayDeque3.add(lf1Var2);
        }
    }

    public abstract boolean i();

    @Override // dc3
    public void release() {
    }
}
