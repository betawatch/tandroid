// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dab implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ dab(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.X1();
                break;
            case 1:
                bwe.Y0(hdbVar.a, hdbVar.K0, hdbVar.getContext());
                break;
            default:
                hdbVar.X1();
                break;
        }
    }
}
