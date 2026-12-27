// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eae implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;

    public /* synthetic */ eae(mae maeVar, byte b) {
        this.a = b;
        this.b = maeVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        mae maeVar = this.b;
        switch (b) {
            case 0:
                maeVar.finishFragment();
                break;
            case 1:
                maeVar.J0();
                maeVar.finishFragment();
                break;
            case 2:
                maeVar.U = "";
                maeVar.M0(false);
                break;
            case 3:
                maeVar.q0();
                break;
            default:
                maeVar.w0();
                break;
        }
    }
}
