// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class db6 extends y1 {
    public final bb6 a;
    public boolean b;
    public int c;

    public db6(bb6 bb6Var) {
        this.a = bb6Var;
    }

    @Override // y1
    public final boolean b(fl0 fl0Var) {
        if (!(fl0Var instanceof ib6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        if (or3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return im2.a(or3Var.b);
    }
}
