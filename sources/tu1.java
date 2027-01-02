// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tu1 {
    public cr1 a;
    public int b;
    public long c;
    public a9c d;
    public int e;
    public boolean f;

    public final boolean a(n57 n57Var) {
        if (n57Var == null) {
            return false;
        }
        if (n57Var.j1() == this.b) {
            return true;
        }
        a9c a9cVar = this.d;
        if (a9cVar == null || n57Var.k != a9cVar) {
            return this.c != 0 && n57Var.h1() == this.c;
        }
        return true;
    }

    public final boolean b(int i, long j) {
        this.d = null;
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i != 0) {
            return true;
        }
        this.f = false;
        return true;
    }

    public final void c(n57 n57Var) {
        b(n57Var.j1(), n57Var.h1());
        this.d = n57Var.k;
    }
}
