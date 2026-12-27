// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ah1 implements exb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public yg1 d;
    public long e;
    public long f;
    public long g;

    public ah1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new yg1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            te1 te1Var = new te1((Object) this, (byte) 3);
            zg1 zg1Var = new zg1();
            zg1Var.c = te1Var;
            arrayDeque.add(zg1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // ne3
    public final void a(long j) {
        this.g = j;
    }

    @Override // exb
    public final void b(long j) {
        this.e = j;
    }

    @Override // ne3
    public final Object d() {
        v2h.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        yg1 yg1Var = (yg1) arrayDeque.pollFirst();
        this.d = yg1Var;
        return yg1Var;
    }

    @Override // ne3
    public final void e(Object obj) {
        jxb jxbVar = (jxb) obj;
        v2h.f(jxbVar == this.d);
        yg1 yg1Var = (yg1) jxbVar;
        if (!yg1Var.isEndOfStream()) {
            long j = yg1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    yg1Var.clear();
                    this.a.add(yg1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        yg1Var.s = j3;
        this.c.add(yg1Var);
        this.d = null;
    }

    public abstract jb5 f();

    @Override // ne3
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
            yg1 yg1Var = (yg1) arrayDeque2.poll();
            String str = ufe.a;
            yg1Var.clear();
            arrayDeque.add(yg1Var);
        }
        yg1 yg1Var2 = this.d;
        if (yg1Var2 != null) {
            yg1Var2.clear();
            arrayDeque.add(yg1Var2);
            this.d = null;
        }
    }

    public abstract void g(yg1 yg1Var);

    @Override // ne3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public kxb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            yg1 yg1Var = (yg1) arrayDeque2.peek();
            String str = ufe.a;
            if (yg1Var.e > this.e) {
                return null;
            }
            yg1 yg1Var2 = (yg1) arrayDeque2.poll();
            boolean isEndOfStream = yg1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                kxb kxbVar = (kxb) arrayDeque.pollFirst();
                kxbVar.addFlag(4);
                yg1Var2.clear();
                arrayDeque3.add(yg1Var2);
                return kxbVar;
            }
            g(yg1Var2);
            if (i()) {
                jb5 f = f();
                kxb kxbVar2 = (kxb) arrayDeque.pollFirst();
                long j = yg1Var2.e;
                kxbVar2.timeUs = j;
                kxbVar2.a = f;
                kxbVar2.b = j;
                yg1Var2.clear();
                arrayDeque3.add(yg1Var2);
                return kxbVar2;
            }
            yg1Var2.clear();
            arrayDeque3.add(yg1Var2);
        }
    }

    public abstract boolean i();

    @Override // ne3
    public void release() {
    }
}
