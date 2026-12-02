// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
