// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ef1 implements lhb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public cf1 d;
    public long e;
    public long f;
    public long g;

    public ef1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new cf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            xc1 xc1Var = new xc1((Object) this, (byte) 3);
            df1 df1Var = new df1();
            df1Var.c = xc1Var;
            arrayDeque.add(df1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // da3
    public final void a(long j) {
        this.g = j;
    }

    @Override // lhb
    public final void b(long j) {
        this.e = j;
    }

    @Override // da3
    public final Object d() {
        a7i.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        cf1 cf1Var = (cf1) arrayDeque.pollFirst();
        this.d = cf1Var;
        return cf1Var;
    }

    @Override // da3
    public final void e(Object obj) {
        qhb qhbVar = (qhb) obj;
        a7i.f(qhbVar == this.d);
        cf1 cf1Var = (cf1) qhbVar;
        if (!cf1Var.isEndOfStream()) {
            long j = cf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    cf1Var.clear();
                    this.a.add(cf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        cf1Var.s = j3;
        this.c.add(cf1Var);
        this.d = null;
    }

    public abstract dig f();

    @Override // da3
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
            cf1 cf1Var = (cf1) arrayDeque2.poll();
            String str = pjf.a;
            cf1Var.clear();
            arrayDeque.add(cf1Var);
        }
        cf1 cf1Var2 = this.d;
        if (cf1Var2 != null) {
            cf1Var2.clear();
            arrayDeque.add(cf1Var2);
            this.d = null;
        }
    }

    public abstract void g(cf1 cf1Var);

    @Override // da3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public rhb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            cf1 cf1Var = (cf1) arrayDeque2.peek();
            String str = pjf.a;
            if (cf1Var.e > this.e) {
                return null;
            }
            cf1 cf1Var2 = (cf1) arrayDeque2.poll();
            boolean isEndOfStream = cf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                rhb rhbVar = (rhb) arrayDeque.pollFirst();
                rhbVar.addFlag(4);
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return rhbVar;
            }
            g(cf1Var2);
            if (i()) {
                dig f = f();
                rhb rhbVar2 = (rhb) arrayDeque.pollFirst();
                long j = cf1Var2.e;
                rhbVar2.timeUs = j;
                rhbVar2.a = f;
                rhbVar2.b = j;
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return rhbVar2;
            }
            cf1Var2.clear();
            arrayDeque3.add(cf1Var2);
        }
    }

    public abstract boolean i();

    @Override // da3
    public void release() {
    }
}
