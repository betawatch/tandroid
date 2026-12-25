// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fh1 implements lxb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public dh1 d;
    public long e;
    public long f;
    public long g;

    public fh1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new dh1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ye1 ye1Var = new ye1((Object) this, (byte) 3);
            eh1 eh1Var = new eh1();
            eh1Var.c = ye1Var;
            arrayDeque.add(eh1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // ue3
    public final void a(long j) {
        this.g = j;
    }

    @Override // lxb
    public final void b(long j) {
        this.e = j;
    }

    @Override // ue3
    public final Object d() {
        tjf.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        dh1 dh1Var = (dh1) arrayDeque.pollFirst();
        this.d = dh1Var;
        return dh1Var;
    }

    @Override // ue3
    public final void e(Object obj) {
        qxb qxbVar = (qxb) obj;
        tjf.f(qxbVar == this.d);
        dh1 dh1Var = (dh1) qxbVar;
        if (!dh1Var.isEndOfStream()) {
            long j = dh1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    dh1Var.clear();
                    this.a.add(dh1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        dh1Var.s = j3;
        this.c.add(dh1Var);
        this.d = null;
    }

    public abstract ob5 f();

    @Override // ue3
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
            dh1 dh1Var = (dh1) arrayDeque2.poll();
            String str = swc.a;
            dh1Var.clear();
            arrayDeque.add(dh1Var);
        }
        dh1 dh1Var2 = this.d;
        if (dh1Var2 != null) {
            dh1Var2.clear();
            arrayDeque.add(dh1Var2);
            this.d = null;
        }
    }

    public abstract void g(dh1 dh1Var);

    @Override // ue3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public rxb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            dh1 dh1Var = (dh1) arrayDeque2.peek();
            String str = swc.a;
            if (dh1Var.e > this.e) {
                return null;
            }
            dh1 dh1Var2 = (dh1) arrayDeque2.poll();
            boolean isEndOfStream = dh1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                rxb rxbVar = (rxb) arrayDeque.pollFirst();
                rxbVar.addFlag(4);
                dh1Var2.clear();
                arrayDeque3.add(dh1Var2);
                return rxbVar;
            }
            g(dh1Var2);
            if (i()) {
                ob5 f = f();
                rxb rxbVar2 = (rxb) arrayDeque.pollFirst();
                long j = dh1Var2.e;
                rxbVar2.timeUs = j;
                rxbVar2.a = f;
                rxbVar2.b = j;
                dh1Var2.clear();
                arrayDeque3.add(dh1Var2);
                return rxbVar2;
            }
            dh1Var2.clear();
            arrayDeque3.add(dh1Var2);
        }
    }

    public abstract boolean i();

    @Override // ue3
    public void release() {
    }
}
