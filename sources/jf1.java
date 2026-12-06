// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class jf1 implements amb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public hf1 d;
    public long e;
    public long f;
    public long g;

    public jf1() {
        byte b = 0;
        for (int i = 0; i < 10; i++) {
            this.a.add(new hf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            gf1 gf1Var = new gf1(this, b);
            if1 if1Var = new if1();
            if1Var.c = gf1Var;
            arrayDeque.add(if1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // rb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // amb
    public final void b(long j) {
        this.e = j;
    }

    @Override // rb3
    public final Object d() {
        u4f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        hf1 hf1Var = (hf1) arrayDeque.pollFirst();
        this.d = hf1Var;
        return hf1Var;
    }

    @Override // rb3
    public final void e(Object obj) {
        fmb fmbVar = (fmb) obj;
        u4f.f(fmbVar == this.d);
        hf1 hf1Var = (hf1) fmbVar;
        if (!hf1Var.isEndOfStream()) {
            long j = hf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    hf1Var.clear();
                    this.a.add(hf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        hf1Var.s = j3;
        this.c.add(hf1Var);
        this.d = null;
    }

    public abstract kf1 f();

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
            hf1 hf1Var = (hf1) arrayDeque2.poll();
            String str = dkc.a;
            hf1Var.clear();
            arrayDeque.add(hf1Var);
        }
        hf1 hf1Var2 = this.d;
        if (hf1Var2 != null) {
            hf1Var2.clear();
            arrayDeque.add(hf1Var2);
            this.d = null;
        }
    }

    public abstract void g(hf1 hf1Var);

    @Override // rb3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public gmb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            hf1 hf1Var = (hf1) arrayDeque2.peek();
            String str = dkc.a;
            if (hf1Var.e > this.e) {
                return null;
            }
            hf1 hf1Var2 = (hf1) arrayDeque2.poll();
            boolean isEndOfStream = hf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                gmb gmbVar = (gmb) arrayDeque.pollFirst();
                gmbVar.addFlag(4);
                hf1Var2.clear();
                arrayDeque3.add(hf1Var2);
                return gmbVar;
            }
            g(hf1Var2);
            if (i()) {
                kf1 f = f();
                gmb gmbVar2 = (gmb) arrayDeque.pollFirst();
                long j = hf1Var2.e;
                gmbVar2.timeUs = j;
                gmbVar2.a = f;
                gmbVar2.b = j;
                hf1Var2.clear();
                arrayDeque3.add(hf1Var2);
                return gmbVar2;
            }
            hf1Var2.clear();
            arrayDeque3.add(hf1Var2);
        }
    }

    public abstract boolean i();

    @Override // rb3
    public void release() {
    }
}
