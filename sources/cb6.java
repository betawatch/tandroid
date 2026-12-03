// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cb6 extends y1 {
    public final ab6 a;
    public boolean b;
    public int c;

    public cb6(ab6 ab6Var) {
        this.a = ab6Var;
    }

    @Override // y1
    public final boolean b(el0 el0Var) {
        if (!(el0Var instanceof hb6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return hm2.a(nr3Var.b);
    }
}
