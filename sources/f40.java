// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f40 {
    public final xp5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public g40 d;
    public g40 e;
    public boolean f;

    public f40(xp5 xp5Var) {
        this.a = xp5Var;
        g40 g40Var = g40.e;
        this.d = g40Var;
        this.e = g40Var;
        this.f = false;
    }

    public final g40 a(g40 g40Var) {
        if (g40Var.equals(g40.e)) {
            throw new j40(g40Var);
        }
        int i = 0;
        while (true) {
            xp5 xp5Var = this.a;
            if (i >= xp5Var.size()) {
                this.e = g40Var;
                return g40Var;
            }
            k40 k40Var = (k40) xp5Var.get(i);
            g40 h = k40Var.h(g40Var);
            if (k40Var.isActive()) {
                d7i.q(!h.equals(g40.e));
                g40Var = h;
            }
            i++;
        }
    }

    public final void b(i40 i40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            xp5 xp5Var = this.a;
            if (i >= xp5Var.size()) {
                break;
            }
            k40 k40Var = (k40) xp5Var.get(i);
            k40Var.f(i40Var);
            if (k40Var.isActive()) {
                h40 h40Var = new h40();
                long j = i40Var.a;
                h40Var.a = j;
                h40Var.b = i40Var.b;
                h40Var.c = i40Var.c;
                h40Var.a = k40Var.j(j);
                i40Var = h40Var.a();
                arrayList.add(k40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((k40) arrayList.get(i2)).e();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return k40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(k40.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((k40) this.b.get(c())).d() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f40)) {
            return false;
        }
        xp5 xp5Var = ((f40) obj).a;
        xp5 xp5Var2 = this.a;
        if (xp5Var2.size() != xp5Var.size()) {
            return false;
        }
        for (int i = 0; i < xp5Var2.size(); i++) {
            if (xp5Var2.get(i) != xp5Var.get(i)) {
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
                    k40 k40Var = (k40) arrayList.get(i);
                    if (!k40Var.d()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : k40.a;
                        long remaining = byteBuffer2.remaining();
                        k40Var.g(byteBuffer2);
                        this.c[i] = k40Var.e();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((k40) arrayList.get(i + 1)).i();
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
        ((k40) this.b.get(0)).i();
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
            xp5 xp5Var = this.a;
            if (i >= xp5Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                g40 g40Var = g40.e;
                this.d = g40Var;
                this.e = g40Var;
                this.f = false;
                return;
            }
            k40 k40Var = (k40) xp5Var.get(i);
            k40Var.f(i40.d);
            k40Var.reset();
            i++;
        }
    }
}
