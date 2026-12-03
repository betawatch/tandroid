// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ef1 implements fkb {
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
            se1 se1Var = new se1((Object) this, (byte) 1);
            df1 df1Var = new df1();
            df1Var.c = se1Var;
            arrayDeque.add(df1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // nb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // fkb
    public final void b(long j) {
        this.e = j;
    }

    @Override // nb3
    public final Object d() {
        v2f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        cf1 cf1Var = (cf1) arrayDeque.pollFirst();
        this.d = cf1Var;
        return cf1Var;
    }

    @Override // nb3
    public final void e(Object obj) {
        kkb kkbVar = (kkb) obj;
        v2f.f(kkbVar == this.d);
        cf1 cf1Var = (cf1) kkbVar;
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

    public abstract ff1 f();

    @Override // nb3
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
            String str = hic.a;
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

    @Override // nb3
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
            cf1 cf1Var = (cf1) arrayDeque2.peek();
            String str = hic.a;
            if (cf1Var.e > this.e) {
                return null;
            }
            cf1 cf1Var2 = (cf1) arrayDeque2.poll();
            boolean isEndOfStream = cf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                lkb lkbVar = (lkb) arrayDeque.pollFirst();
                lkbVar.addFlag(4);
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return lkbVar;
            }
            g(cf1Var2);
            if (i()) {
                ff1 f = f();
                lkb lkbVar2 = (lkb) arrayDeque.pollFirst();
                long j = cf1Var2.e;
                lkbVar2.timeUs = j;
                lkbVar2.a = f;
                lkbVar2.b = j;
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return lkbVar2;
            }
            cf1Var2.clear();
            arrayDeque3.add(cf1Var2);
        }
    }

    public abstract boolean i();

    @Override // nb3
    public void release() {
    }
}
