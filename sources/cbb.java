// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements cyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ cbb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // cyc
    public final Object run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                return mebVar.j();
            default:
                if (mebVar.L) {
                    return null;
                }
                return mebVar.U0();
        }
    }
}
