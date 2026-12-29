// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m4f implements twa {
    public int a;
    public boolean b;
    public final /* synthetic */ n4f c;

    public m4f(n4f n4fVar) {
        this.c = n4fVar;
    }

    @Override // twa
    public final void R(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > nm.M(20.0f)) {
            n4f n4fVar = this.c;
            if (n4fVar.b0) {
                return;
            }
            n4fVar.i0.s0 = false;
            n4fVar.b0 = true;
        }
    }
}
