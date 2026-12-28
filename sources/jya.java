// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jya implements uy2, rz2 {
    public final uy2 a;
    public final hz2 b;

    public jya(uy2 uy2Var, hz2 hz2Var) {
        this.a = uy2Var;
        this.b = hz2Var;
    }

    @Override // rz2
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.a;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override // uy2
    public final hz2 getContext() {
        return this.b;
    }

    @Override // uy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
