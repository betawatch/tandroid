// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class df1 implements fkb {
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

    @Override // fkb
    public final void b(long j) {
        this.e = j;
    }

    @Override // mb3
    public final Object d() {
        w2f.p(this.d == null);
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
        kkb kkbVar = (kkb) obj;
        w2f.f(kkbVar == this.d);
        bf1 bf1Var = (bf1) kkbVar;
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
            String str = hic.a;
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
    public lkb c() {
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
            String str = hic.a;
            if (bf1Var.e > this.e) {
                return null;
            }
            bf1 bf1Var2 = (bf1) arrayDeque2.poll();
            boolean isEndOfStream = bf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                lkb lkbVar = (lkb) arrayDeque.pollFirst();
                lkbVar.addFlag(4);
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return lkbVar;
            }
            g(bf1Var2);
            if (i()) {
                ef1 f = f();
                lkb lkbVar2 = (lkb) arrayDeque.pollFirst();
                long j = bf1Var2.e;
                lkbVar2.timeUs = j;
                lkbVar2.a = f;
                lkbVar2.b = j;
                bf1Var2.clear();
                arrayDeque3.add(bf1Var2);
                return lkbVar2;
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
