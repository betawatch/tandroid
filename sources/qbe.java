// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qbe implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ybe b;

    public /* synthetic */ qbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.finishFragment();
                break;
            case 1:
                ybeVar.J0();
                ybeVar.finishFragment();
                break;
            case 2:
                ybeVar.U = "";
                ybeVar.M0(false);
                break;
            case 3:
                ybeVar.q0();
                break;
            default:
                ybeVar.w0();
                break;
        }
    }
}
