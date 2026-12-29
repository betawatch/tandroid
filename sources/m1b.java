// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m1b implements mbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ m1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // mbf
    public final Object run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                return v4bVar.i();
            default:
                if (v4bVar.L) {
                    return null;
                }
                return v4bVar.U0();
        }
    }
}
