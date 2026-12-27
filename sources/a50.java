// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a50 {
    public final r06 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public b50 d;
    public b50 e;
    public boolean f;

    public a50(r06 r06Var) {
        this.a = r06Var;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.f = false;
    }

    public final b50 a(b50 b50Var) {
        if (b50Var.equals(b50.e)) {
            throw new e50(b50Var);
        }
        int i = 0;
        while (true) {
            r06 r06Var = this.a;
            if (i >= r06Var.size()) {
                this.e = b50Var;
                return b50Var;
            }
            f50 f50Var = (f50) r06Var.get(i);
            b50 g = f50Var.g(b50Var);
            if (f50Var.isActive()) {
                v2h.q(!g.equals(b50.e));
                b50Var = g;
            }
            i++;
        }
    }

    public final void b(d50 d50Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            r06 r06Var = this.a;
            if (i >= r06Var.size()) {
                break;
            }
            f50 f50Var = (f50) r06Var.get(i);
            f50Var.e(d50Var);
            if (f50Var.isActive()) {
                c50 c50Var = new c50();
                long j = d50Var.a;
                c50Var.a = j;
                c50Var.b = d50Var.b;
                c50Var.c = d50Var.c;
                c50Var.a = f50Var.i(j);
                d50Var = c50Var.a();
                arrayList.add(f50Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((f50) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return f50.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(f50.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((f50) this.b.get(c())).c() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        r06 r06Var = ((a50) obj).a;
        r06 r06Var2 = this.a;
        if (r06Var2.size() != r06Var.size()) {
            return false;
        }
        for (int i = 0; i < r06Var2.size(); i++) {
            if (r06Var2.get(i) != r06Var.get(i)) {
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
                    f50 f50Var = (f50) arrayList.get(i);
                    if (!f50Var.c()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : f50.a;
                        long remaining = byteBuffer2.remaining();
                        f50Var.f(byteBuffer2);
                        this.c[i] = f50Var.d();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((f50) arrayList.get(i + 1)).h();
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
        ((f50) this.b.get(0)).h();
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
            r06 r06Var = this.a;
            if (i >= r06Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                b50 b50Var = b50.e;
                this.d = b50Var;
                this.e = b50Var;
                this.f = false;
                return;
            }
            f50 f50Var = (f50) r06Var.get(i);
            f50Var.e(d50.d);
            f50Var.reset();
            i++;
        }
    }
}
