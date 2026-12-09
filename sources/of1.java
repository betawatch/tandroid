// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class of1 implements wmb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public mf1 d;
    public long e;
    public long f;
    public long g;

    public of1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new mf1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            cf1 cf1Var = new cf1((Object) this, (byte) 1);
            nf1 nf1Var = new nf1();
            nf1Var.c = cf1Var;
            arrayDeque.add(nf1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // wb3
    public final void a(long j) {
        this.g = j;
    }

    @Override // wmb
    public final void b(long j) {
        this.e = j;
    }

    @Override // wb3
    public final Object d() {
        p5f.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        mf1 mf1Var = (mf1) arrayDeque.pollFirst();
        this.d = mf1Var;
        return mf1Var;
    }

    @Override // wb3
    public final void e(Object obj) {
        bnb bnbVar = (bnb) obj;
        p5f.f(bnbVar == this.d);
        mf1 mf1Var = (mf1) bnbVar;
        if (!mf1Var.isEndOfStream()) {
            long j = mf1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    mf1Var.clear();
                    this.a.add(mf1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        mf1Var.s = j3;
        this.c.add(mf1Var);
        this.d = null;
    }

    public abstract xu9 f();

    @Override // wb3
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
            mf1 mf1Var = (mf1) arrayDeque2.poll();
            String str = wkc.a;
            mf1Var.clear();
            arrayDeque.add(mf1Var);
        }
        mf1 mf1Var2 = this.d;
        if (mf1Var2 != null) {
            mf1Var2.clear();
            arrayDeque.add(mf1Var2);
            this.d = null;
        }
    }

    public abstract void g(mf1 mf1Var);

    @Override // wb3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public cnb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            mf1 mf1Var = (mf1) arrayDeque2.peek();
            String str = wkc.a;
            if (mf1Var.e > this.e) {
                return null;
            }
            mf1 mf1Var2 = (mf1) arrayDeque2.poll();
            boolean isEndOfStream = mf1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                cnb cnbVar = (cnb) arrayDeque.pollFirst();
                cnbVar.addFlag(4);
                mf1Var2.clear();
                arrayDeque3.add(mf1Var2);
                return cnbVar;
            }
            g(mf1Var2);
            if (i()) {
                xu9 f = f();
                cnb cnbVar2 = (cnb) arrayDeque.pollFirst();
                long j = mf1Var2.e;
                cnbVar2.timeUs = j;
                cnbVar2.a = f;
                cnbVar2.b = j;
                mf1Var2.clear();
                arrayDeque3.add(mf1Var2);
                return cnbVar2;
            }
            mf1Var2.clear();
            arrayDeque3.add(mf1Var2);
        }
    }

    public abstract boolean i();

    @Override // wb3
    public void release() {
    }
}
