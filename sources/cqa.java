// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cqa implements pjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ cqa(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // pjf
    public final Object run() {
        byte b = this.a;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                if (btaVar.L) {
                    return null;
                }
                return btaVar.U0();
            default:
                return btaVar.j();
        }
    }
}
