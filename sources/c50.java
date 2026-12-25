// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c50 {
    public final x06 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public d50 d;
    public d50 e;
    public boolean f;

    public c50(x06 x06Var) {
        this.a = x06Var;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.f = false;
    }

    public final d50 a(d50 d50Var) {
        if (d50Var.equals(d50.e)) {
            throw new g50(d50Var);
        }
        int i = 0;
        while (true) {
            x06 x06Var = this.a;
            if (i >= x06Var.size()) {
                this.e = d50Var;
                return d50Var;
            }
            h50 h50Var = (h50) x06Var.get(i);
            d50 g = h50Var.g(d50Var);
            if (h50Var.isActive()) {
                tjf.q(!g.equals(d50.e));
                d50Var = g;
            }
            i++;
        }
    }

    public final void b(f50 f50Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            x06 x06Var = this.a;
            if (i >= x06Var.size()) {
                break;
            }
            h50 h50Var = (h50) x06Var.get(i);
            h50Var.e(f50Var);
            if (h50Var.isActive()) {
                e50 e50Var = new e50();
                long j = f50Var.a;
                e50Var.a = j;
                e50Var.b = f50Var.b;
                e50Var.c = f50Var.c;
                e50Var.a = h50Var.i(j);
                f50Var = e50Var.a();
                arrayList.add(h50Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((h50) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return h50.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(h50.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((h50) this.b.get(c())).c() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c50)) {
            return false;
        }
        x06 x06Var = ((c50) obj).a;
        x06 x06Var2 = this.a;
        if (x06Var2.size() != x06Var.size()) {
            return false;
        }
        for (int i = 0; i < x06Var2.size(); i++) {
            if (x06Var2.get(i) != x06Var.get(i)) {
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
                    h50 h50Var = (h50) arrayList.get(i);
                    if (!h50Var.c()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : h50.a;
                        long remaining = byteBuffer2.remaining();
                        h50Var.f(byteBuffer2);
                        this.c[i] = h50Var.d();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((h50) arrayList.get(i + 1)).h();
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
        ((h50) this.b.get(0)).h();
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
            x06 x06Var = this.a;
            if (i >= x06Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                d50 d50Var = d50.e;
                this.d = d50Var;
                this.e = d50Var;
                this.f = false;
                return;
            }
            h50 h50Var = (h50) x06Var.get(i);
            h50Var.e(f50.d);
            h50Var.reset();
            i++;
        }
    }
}
