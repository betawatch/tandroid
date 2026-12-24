// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lbb implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ lbb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.X1();
                break;
            case 1:
                ied.W0(mebVar.a, mebVar.K0, mebVar.getContext());
                break;
            default:
                mebVar.X1();
                break;
        }
    }
}
