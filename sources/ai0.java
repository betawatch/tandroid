// default package

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ai0 implements k85 {
    public final i5c a;
    public i85 b;
    public j85 c;
    public h85 d = new xz(11);
    public Executor e = bu3.a;
    public int f = -1;
    public int g = -1;

    public ai0(int i, boolean z) {
        this.a = new i5c(i, z);
        byte b = 14;
        this.b = new jsf(b);
        this.c = new pvf(b);
    }

    public h4b a(int i, int i2) {
        return new h4b(i, i2);
    }

    @Override // k85
    public final void b() {
        this.c.h();
    }

    @Override // k85
    public void c(e85 e85Var, l85 l85Var, long j) {
        try {
            int i = this.f;
            int i2 = l85Var.c;
            int i3 = l85Var.d;
            i5c i5cVar = this.a;
            if (i != i2 || this.g != i3 || !((j66) i5cVar.e()).hasNext()) {
                int i4 = l85Var.c;
                this.f = i4;
                this.g = i3;
                h4b a = a(i4, i3);
                i5cVar.c(e85Var, a.a, a.b);
            }
            l85 f = i5cVar.f();
            c0e.n(f.b, f.c, f.d);
            if (i()) {
                c0e.f();
            }
            h(l85Var.a, j);
            this.b.g0(l85Var);
            this.c.Z0(f, j);
        } catch (kyc | n85 e) {
            this.e.execute(new n40(this, e, (byte) 7));
        }
    }

    @Override // k85
    public void d(l85 l85Var) {
        i5c i5cVar = this.a;
        ArrayDeque arrayDeque = i5cVar.b;
        if (arrayDeque.contains(l85Var)) {
            nif.q(arrayDeque.contains(l85Var));
            arrayDeque.remove(l85Var);
            i5cVar.a.add(l85Var);
            this.b.G();
        }
    }

    @Override // k85
    public final void e(Executor executor, ni3 ni3Var) {
        this.e = executor;
        this.d = ni3Var;
    }

    @Override // k85
    public final void f(p97 p97Var) {
        this.c = p97Var;
    }

    @Override // k85
    public void flush() {
        i5c i5cVar = this.a;
        ArrayDeque arrayDeque = i5cVar.a;
        ArrayDeque arrayDeque2 = i5cVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.O0();
        for (int i = 0; i < i5cVar.c; i++) {
            this.b.G();
        }
    }

    @Override // k85
    public final void g(i85 i85Var) {
        this.b = i85Var;
        for (int i = 0; i < this.a.d(); i++) {
            i85Var.G();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
