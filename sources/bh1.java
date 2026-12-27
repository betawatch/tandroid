// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bh1 implements kyb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public zg1 d;
    public long e;
    public long f;
    public long g;

    public bh1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new zg1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ue1 ue1Var = new ue1((Object) this, (byte) 3);
            ah1 ah1Var = new ah1();
            ah1Var.c = ue1Var;
            arrayDeque.add(ah1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // oe3
    public final void a(long j) {
        this.g = j;
    }

    @Override // kyb
    public final void b(long j) {
        this.e = j;
    }

    @Override // oe3
    public final Object d() {
        i4h.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        zg1 zg1Var = (zg1) arrayDeque.pollFirst();
        this.d = zg1Var;
        return zg1Var;
    }

    @Override // oe3
    public final void e(Object obj) {
        pyb pybVar = (pyb) obj;
        i4h.f(pybVar == this.d);
        zg1 zg1Var = (zg1) pybVar;
        if (!zg1Var.isEndOfStream()) {
            long j = zg1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    zg1Var.clear();
                    this.a.add(zg1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        zg1Var.s = j3;
        this.c.add(zg1Var);
        this.d = null;
    }

    public abstract kb5 f();

    @Override // oe3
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
            zg1 zg1Var = (zg1) arrayDeque2.poll();
            String str = ghe.a;
            zg1Var.clear();
            arrayDeque.add(zg1Var);
        }
        zg1 zg1Var2 = this.d;
        if (zg1Var2 != null) {
            zg1Var2.clear();
            arrayDeque.add(zg1Var2);
            this.d = null;
        }
    }

    public abstract void g(zg1 zg1Var);

    @Override // oe3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public qyb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            zg1 zg1Var = (zg1) arrayDeque2.peek();
            String str = ghe.a;
            if (zg1Var.e > this.e) {
                return null;
            }
            zg1 zg1Var2 = (zg1) arrayDeque2.poll();
            boolean isEndOfStream = zg1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                qyb qybVar = (qyb) arrayDeque.pollFirst();
                qybVar.addFlag(4);
                zg1Var2.clear();
                arrayDeque3.add(zg1Var2);
                return qybVar;
            }
            g(zg1Var2);
            if (i()) {
                kb5 f = f();
                qyb qybVar2 = (qyb) arrayDeque.pollFirst();
                long j = zg1Var2.e;
                qybVar2.timeUs = j;
                qybVar2.a = f;
                qybVar2.b = j;
                zg1Var2.clear();
                arrayDeque3.add(zg1Var2);
                return qybVar2;
            }
            zg1Var2.clear();
            arrayDeque3.add(zg1Var2);
        }
    }

    public abstract boolean i();

    @Override // oe3
    public void release() {
    }
}
