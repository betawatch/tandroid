// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ig1 implements pwb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public gg1 d;
    public long e;
    public long f;
    public long g;

    public ig1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new gg1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            wf1 wf1Var = new wf1((Object) this, (byte) 1);
            hg1 hg1Var = new hg1();
            hg1Var.c = wf1Var;
            arrayDeque.add(hg1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // sd3
    public final void a(long j) {
        this.g = j;
    }

    @Override // pwb
    public final void b(long j) {
        this.e = j;
    }

    @Override // sd3
    public final Object d() {
        nif.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        gg1 gg1Var = (gg1) arrayDeque.pollFirst();
        this.d = gg1Var;
        return gg1Var;
    }

    @Override // sd3
    public final void e(Object obj) {
        uwb uwbVar = (uwb) obj;
        nif.f(uwbVar == this.d);
        gg1 gg1Var = (gg1) uwbVar;
        if (!gg1Var.isEndOfStream()) {
            long j = gg1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    gg1Var.clear();
                    this.a.add(gg1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        gg1Var.s = j3;
        this.c.add(gg1Var);
        this.d = null;
    }

    public abstract jg1 f();

    @Override // sd3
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
            gg1 gg1Var = (gg1) arrayDeque2.poll();
            String str = ovc.a;
            gg1Var.clear();
            arrayDeque.add(gg1Var);
        }
        gg1 gg1Var2 = this.d;
        if (gg1Var2 != null) {
            gg1Var2.clear();
            arrayDeque.add(gg1Var2);
            this.d = null;
        }
    }

    public abstract void g(gg1 gg1Var);

    @Override // sd3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public vwb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            gg1 gg1Var = (gg1) arrayDeque2.peek();
            String str = ovc.a;
            if (gg1Var.e > this.e) {
                return null;
            }
            gg1 gg1Var2 = (gg1) arrayDeque2.poll();
            boolean isEndOfStream = gg1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                vwb vwbVar = (vwb) arrayDeque.pollFirst();
                vwbVar.addFlag(4);
                gg1Var2.clear();
                arrayDeque3.add(gg1Var2);
                return vwbVar;
            }
            g(gg1Var2);
            if (i()) {
                jg1 f = f();
                vwb vwbVar2 = (vwb) arrayDeque.pollFirst();
                long j = gg1Var2.e;
                vwbVar2.timeUs = j;
                vwbVar2.a = f;
                vwbVar2.b = j;
                gg1Var2.clear();
                arrayDeque3.add(gg1Var2);
                return vwbVar2;
            }
            gg1Var2.clear();
            arrayDeque3.add(gg1Var2);
        }
    }

    public abstract boolean i();

    @Override // sd3
    public void release() {
    }
}
