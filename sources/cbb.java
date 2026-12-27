// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ cbb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.X1();
                break;
            case 1:
                pxe.Y0(gebVar.a, gebVar.K0, gebVar.getContext());
                break;
            default:
                gebVar.X1();
                break;
        }
    }
}
