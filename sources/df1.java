// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class df1 implements ekb {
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
            re1 re1Var = new re1((Object) this, (byte) 1);
            cf1 cf1Var = new cf1();
            cf1Var.c = re1Var;
            arrayDeque.add(cf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // mb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // ekb
    public final void b(long j) {
        this.e = j;
    }

    @Override // mb3
    public final Object d() {
        v2f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        bf1 bf1Var = (bf1) arrayDeque.pollFirst();
        this.d = bf1Var;
        return bf1Var;
    }

    @Override // mb3
    public final void e(Object obj) {
        jkb jkbVar = (jkb) obj;
        v2f.f(jkbVar == this.d);
        bf1 bf1Var = (bf1) jkbVar;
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

    public abstract ef1 f();

    @Override // mb3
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
            String str = gic.a;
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

    @Override // mb3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public kkb c() {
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
            String str = gic.a;
            if (bf1Var.e > this.e) {
                return null;
            }
            bf1 bf1Var2 = (bf1) arrayDeque2.poll();
            boolean isEndOfStream = bf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                kkb kkbVar = (kkb) arrayDeque.pollFirst();
                kkbVar.addFlag(4);
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return kkbVar;
            }
            g(bf1Var2);
            if (i()) {
                ef1 f = f();
                kkb kkbVar2 = (kkb) arrayDeque.pollFirst();
                long j = bf1Var2.e;
                kkbVar2.timeUs = j;
                kkbVar2.a = f;
                kkbVar2.b = j;
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return kkbVar2;
            }
            bf1Var2.clear();
            arrayDeque3.add(bf1Var2);
        }
    }

    public abstract boolean i();

    @Override // mb3
    public void release() {
    }
}
