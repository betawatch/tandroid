// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l40 {
    public final fv5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public m40 d;
    public m40 e;
    public boolean f;

    public l40(fv5 fv5Var) {
        this.a = fv5Var;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.f = false;
    }

    public final m40 a(m40 m40Var) {
        if (m40Var.equals(m40.e)) {
            throw new p40(m40Var);
        }
        int i = 0;
        while (true) {
            fv5 fv5Var = this.a;
            if (i >= fv5Var.size()) {
                this.e = m40Var;
                return m40Var;
            }
            q40 q40Var = (q40) fv5Var.get(i);
            m40 g = q40Var.g(m40Var);
            if (q40Var.isActive()) {
                wyh.q(!g.equals(m40.e));
                m40Var = g;
            }
            i++;
        }
    }

    public final void b(o40 o40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            fv5 fv5Var = this.a;
            if (i >= fv5Var.size()) {
                break;
            }
            q40 q40Var = (q40) fv5Var.get(i);
            q40Var.e(o40Var);
            if (q40Var.isActive()) {
                n40 n40Var = new n40();
                long j = o40Var.a;
                n40Var.a = j;
                n40Var.b = o40Var.b;
                n40Var.c = o40Var.c;
                n40Var.a = q40Var.i(j);
                o40Var = n40Var.a();
                arrayList.add(q40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((q40) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return q40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(q40.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((q40) this.b.get(c())).c() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l40)) {
            return false;
        }
        fv5 fv5Var = ((l40) obj).a;
        fv5 fv5Var2 = this.a;
        if (fv5Var2.size() != fv5Var.size()) {
            return false;
        }
        for (int i = 0; i < fv5Var2.size(); i++) {
            if (fv5Var2.get(i) != fv5Var.get(i)) {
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
                    q40 q40Var = (q40) arrayList.get(i);
                    if (!q40Var.c()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : q40.a;
                        long remaining = byteBuffer2.remaining();
                        q40Var.f(byteBuffer2);
                        this.c[i] = q40Var.d();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((q40) arrayList.get(i + 1)).h();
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
        ((q40) this.b.get(0)).h();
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
            fv5 fv5Var = this.a;
            if (i >= fv5Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                m40 m40Var = m40.e;
                this.d = m40Var;
                this.e = m40Var;
                this.f = false;
                return;
            }
            q40 q40Var = (q40) fv5Var.get(i);
            q40Var.e(o40.d);
            q40Var.reset();
            i++;
        }
    }
}
