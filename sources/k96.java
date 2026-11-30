// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k96 extends y1 {
    public final i96 a;
    public boolean b;
    public int c;

    public k96(i96 i96Var) {
        this.a = i96Var;
    }

    @Override // y1
    public final boolean b(hk0 hk0Var) {
        if (!(hk0Var instanceof p96)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        if (zp3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return al2.a(zp3Var.b);
    }
}
