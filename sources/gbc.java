// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ gbc(nbc nbcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = nbcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.r0(bArr);
                break;
            default:
                nbcVar.A0();
                nbcVar.W = bArr;
                nbcVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                nbc nbcVar2 = new nbc(9, nbcVar.V);
                nbcVar2.I = nbcVar.I;
                nbcVar2.H = nbcVar.H;
                nbcVar.presentFragment(nbcVar2, true);
                break;
        }
    }
}
