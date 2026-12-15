// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rf1 implements nob {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public pf1 d;
    public long e;
    public long f;
    public long g;

    public rf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new pf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ff1 ff1Var = new ff1((Object) this, (byte) 1);
            qf1 qf1Var = new qf1();
            qf1Var.c = ff1Var;
            arrayDeque.add(qf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // ic3
    public final void a(long j) {
        this.g = j;
    }

    @Override // nob
    public final void b(long j) {
        this.e = j;
    }

    @Override // ic3
    public final Object d() {
        m7f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        pf1 pf1Var = (pf1) arrayDeque.pollFirst();
        this.d = pf1Var;
        return pf1Var;
    }

    @Override // ic3
    public final void e(Object obj) {
        sob sobVar = (sob) obj;
        m7f.f(sobVar == this.d);
        pf1 pf1Var = (pf1) sobVar;
        if (!pf1Var.isEndOfStream()) {
            long j = pf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    pf1Var.clear();
                    this.a.add(pf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        pf1Var.s = j3;
        this.c.add(pf1Var);
        this.d = null;
    }

    public abstract pv2 f();

    @Override // ic3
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
            pf1 pf1Var = (pf1) arrayDeque2.poll();
            String str = pmc.a;
            pf1Var.clear();
            arrayDeque.add(pf1Var);
        }
        pf1 pf1Var2 = this.d;
        if (pf1Var2 != null) {
            pf1Var2.clear();
            arrayDeque.add(pf1Var2);
            this.d = null;
        }
    }

    public abstract void g(pf1 pf1Var);

    @Override // ic3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public tob c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            pf1 pf1Var = (pf1) arrayDeque2.peek();
            String str = pmc.a;
            if (pf1Var.e > this.e) {
                return null;
            }
            pf1 pf1Var2 = (pf1) arrayDeque2.poll();
            boolean isEndOfStream = pf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                tob tobVar = (tob) arrayDeque.pollFirst();
                tobVar.addFlag(4);
                pf1Var2.clear();
                arrayDeque3.add(pf1Var2);
                return tobVar;
            }
            g(pf1Var2);
            if (i()) {
                pv2 f = f();
                tob tobVar2 = (tob) arrayDeque.pollFirst();
                long j = pf1Var2.e;
                tobVar2.timeUs = j;
                tobVar2.a = f;
                tobVar2.b = j;
                pf1Var2.clear();
                arrayDeque3.add(pf1Var2);
                return tobVar2;
            }
            pf1Var2.clear();
            arrayDeque3.add(pf1Var2);
        }
    }

    public abstract boolean i();

    @Override // ic3
    public void release() {
    }
}
