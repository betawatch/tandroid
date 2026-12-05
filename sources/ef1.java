// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ef1 implements slb {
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

    @Override // mb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // slb
    public final void b(long j) {
        this.e = j;
    }

    @Override // mb3
    public final Object d() {
        q4f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        cf1 cf1Var = (cf1) arrayDeque.pollFirst();
        this.d = cf1Var;
        return cf1Var;
    }

    @Override // mb3
    public final void e(Object obj) {
        xlb xlbVar = (xlb) obj;
        q4f.f(xlbVar == this.d);
        cf1 cf1Var = (cf1) xlbVar;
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

    public abstract p35 f();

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
            cf1 cf1Var = (cf1) arrayDeque2.poll();
            String str = wjc.a;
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

    @Override // mb3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ylb c() {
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
            String str = wjc.a;
            if (cf1Var.e > this.e) {
                return null;
            }
            cf1 cf1Var2 = (cf1) arrayDeque2.poll();
            boolean isEndOfStream = cf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                ylb ylbVar = (ylb) arrayDeque.pollFirst();
                ylbVar.addFlag(4);
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return ylbVar;
            }
            g(cf1Var2);
            if (i()) {
                p35 f = f();
                ylb ylbVar2 = (ylb) arrayDeque.pollFirst();
                long j = cf1Var2.e;
                ylbVar2.timeUs = j;
                ylbVar2.a = f;
                ylbVar2.b = j;
                cf1Var2.clear();
                arrayDeque3.add(cf1Var2);
                return ylbVar2;
            }
            cf1Var2.clear();
            arrayDeque3.add(cf1Var2);
        }
    }

    public abstract boolean i();

    @Override // mb3
    public void release() {
    }
}
