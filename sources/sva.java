// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sva implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ sva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.Y1();
                break;
            case 1:
                zuc.N0(syaVar.a, syaVar.J0, syaVar.getContext());
                break;
            default:
                syaVar.Y1();
                break;
        }
    }
}
