// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u0f implements yua {
    public int a;
    public boolean b;
    public final /* synthetic */ v0f c;

    public u0f(v0f v0fVar) {
        this.c = v0fVar;
    }

    @Override // yua
    public final void R(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > nm.M(20.0f)) {
            v0f v0fVar = this.c;
            if (v0fVar.b0) {
                return;
            }
            v0fVar.i0.s0 = false;
            v0fVar.b0 = true;
        }
    }
}
