// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fd2 {
    public xyb a;
    public boolean b;
    public float c;

    public fd2(xyb xybVar, boolean z) {
        this.a = xybVar;
        this.b = z;
    }

    public final void a(int i, int i2, ed2 ed2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (rd5.t5 || ed2Var.f.size() % 2 != 1) {
                return;
            }
            ed2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fd2.class == obj.getClass()) {
            fd2 fd2Var = (fd2) obj;
            if (this.b == fd2Var.b && z77.G1(this.a.peer) == z77.G1(fd2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
