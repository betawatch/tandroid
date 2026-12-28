// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class sf1 implements omb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public qf1 d;
    public long e;
    public long f;
    public long g;

    public sf1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new qf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            ld1 ld1Var = new ld1((Object) this, (byte) 3);
            rf1 rf1Var = new rf1();
            rf1Var.c = ld1Var;
            arrayDeque.add(rf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // rb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // omb
    public final void b(long j) {
        this.e = j;
    }

    @Override // rb3
    public final Object d() {
        evh.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        qf1 qf1Var = (qf1) arrayDeque.pollFirst();
        this.d = qf1Var;
        return qf1Var;
    }

    @Override // rb3
    public final void e(Object obj) {
        tmb tmbVar = (tmb) obj;
        evh.f(tmbVar == this.d);
        qf1 qf1Var = (qf1) tmbVar;
        if (!qf1Var.isEndOfStream()) {
            long j = qf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    qf1Var.clear();
                    this.a.add(qf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        qf1Var.s = j3;
        this.c.add(qf1Var);
        this.d = null;
    }

    public abstract u6g f();

    @Override // rb3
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
            qf1 qf1Var = (qf1) arrayDeque2.poll();
            String str = t7f.a;
            qf1Var.clear();
            arrayDeque.add(qf1Var);
        }
        qf1 qf1Var2 = this.d;
        if (qf1Var2 != null) {
            qf1Var2.clear();
            arrayDeque.add(qf1Var2);
            this.d = null;
        }
    }

    public abstract void g(qf1 qf1Var);

    @Override // rb3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public umb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            qf1 qf1Var = (qf1) arrayDeque2.peek();
            String str = t7f.a;
            if (qf1Var.e > this.e) {
                return null;
            }
            qf1 qf1Var2 = (qf1) arrayDeque2.poll();
            boolean isEndOfStream = qf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                umb umbVar = (umb) arrayDeque.pollFirst();
                umbVar.addFlag(4);
                qf1Var2.clear();
                arrayDeque3.add(qf1Var2);
                return umbVar;
            }
            g(qf1Var2);
            if (i()) {
                u6g f = f();
                umb umbVar2 = (umb) arrayDeque.pollFirst();
                long j = qf1Var2.e;
                umbVar2.timeUs = j;
                umbVar2.a = f;
                umbVar2.b = j;
                qf1Var2.clear();
                arrayDeque3.add(qf1Var2);
                return umbVar2;
            }
            qf1Var2.clear();
            arrayDeque3.add(qf1Var2);
        }
    }

    public abstract boolean i();

    @Override // rb3
    public void release() {
    }
}
