// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ib6 extends y1 {
    public final hb6 a = new hb6();
    public final int b;
    public boolean c;

    public ib6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(el0 el0Var) {
        if (!this.c) {
            return true;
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
            if (((ym6) this.a.c) == null) {
                return null;
            }
            el0 e = nr3Var.h().e();
            this.c = (e instanceof z28) || (e instanceof hb6);
            return hm2.a(nr3Var.e);
        }
        int i = nr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hm2(-1, nr3Var.c + i2, false);
        }
        return null;
    }
}
