// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oe2 {
    public d1c a;
    public boolean b;
    public float c;

    public oe2(d1c d1cVar, boolean z) {
        this.a = d1cVar;
        this.b = z;
    }

    public final void a(int i, int i2, ne2 ne2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (mg5.t5 || ne2Var.f.size() % 2 != 1) {
                return;
            }
            ne2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oe2.class == obj.getClass()) {
            oe2 oe2Var = (oe2) obj;
            if (this.b == oe2Var.b && xa7.G1(this.a.peer) == xa7.G1(oe2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
