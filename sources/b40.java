// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b40 {
    public final uz5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public c40 d;
    public c40 e;
    public boolean f;

    public b40(uz5 uz5Var) {
        this.a = uz5Var;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.f = false;
    }

    public final c40 a(c40 c40Var) {
        if (c40Var.equals(c40.e)) {
            throw new f40(c40Var);
        }
        int i = 0;
        while (true) {
            uz5 uz5Var = this.a;
            if (i >= uz5Var.size()) {
                this.e = c40Var;
                return c40Var;
            }
            g40 g40Var = (g40) uz5Var.get(i);
            c40 g = g40Var.g(c40Var);
            if (g40Var.isActive()) {
                nif.q(!g.equals(c40.e));
                c40Var = g;
            }
            i++;
        }
    }

    public final void b(e40 e40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            uz5 uz5Var = this.a;
            if (i >= uz5Var.size()) {
                break;
            }
            g40 g40Var = (g40) uz5Var.get(i);
            g40Var.e(e40Var);
            if (g40Var.isActive()) {
                d40 d40Var = new d40();
                long j = e40Var.a;
                d40Var.a = j;
                d40Var.b = e40Var.b;
                d40Var.c = e40Var.c;
                d40Var.a = g40Var.i(j);
                e40Var = d40Var.a();
                arrayList.add(g40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((g40) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return g40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(g40.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((g40) this.b.get(c())).c() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b40)) {
            return false;
        }
        uz5 uz5Var = ((b40) obj).a;
        uz5 uz5Var2 = this.a;
        if (uz5Var2.size() != uz5Var.size()) {
            return false;
        }
        for (int i = 0; i < uz5Var2.size(); i++) {
            if (uz5Var2.get(i) != uz5Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return !this.b.isEmpty();
    }

    public final void g(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            int i = 0;
            while (i <= c()) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    g40 g40Var = (g40) arrayList.get(i);
                    if (!g40Var.c()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : g40.a;
                        long remaining = byteBuffer2.remaining();
                        g40Var.f(byteBuffer2);
                        this.c[i] = g40Var.d();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((g40) arrayList.get(i + 1)).h();
                    }
                }
                i++;
            }
        }
    }

    public final void h() {
        if (!f() || this.f) {
            return;
        }
        this.f = true;
        ((g40) this.b.get(0)).h();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(ByteBuffer byteBuffer) {
        if (!f() || this.f) {
            return;
        }
        g(byteBuffer);
    }

    public final void j() {
        int i = 0;
        while (true) {
            uz5 uz5Var = this.a;
            if (i >= uz5Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                c40 c40Var = c40.e;
                this.d = c40Var;
                this.e = c40Var;
                this.f = false;
                return;
            }
            g40 g40Var = (g40) uz5Var.get(i);
            g40Var.e(e40.d);
            g40Var.reset();
            i++;
        }
    }
}
