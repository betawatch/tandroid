// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ouc implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uuc b;

    public /* synthetic */ ouc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                uucVar.c.setScaleX(f);
                uucVar.c.setScaleY(f);
                break;
            default:
                uucVar.Q = f2;
                break;
        }
    }
}
