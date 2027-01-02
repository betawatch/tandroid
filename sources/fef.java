// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fef implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;

    public /* synthetic */ fef(mef mefVar, byte b) {
        this.a = b;
        this.b = mefVar;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        mef mefVar = this.b;
        switch (b) {
            case 0:
                mefVar.J0();
                mefVar.finishFragment();
                break;
            case 1:
                mefVar.U = "";
                mefVar.M0(false);
                break;
            case 2:
                mefVar.p0();
                break;
            case 3:
                mefVar.w0();
                break;
            default:
                mefVar.finishFragment();
                break;
        }
    }
}
