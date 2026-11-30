// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sja implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yma b;

    public /* synthetic */ sja(yma ymaVar, byte b) {
        this.a = b;
        this.b = ymaVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        yaa yaaVar;
        byte b = this.a;
        yma ymaVar = this.b;
        t9b t9bVar = (t9b) obj;
        switch (b) {
            case 0:
                ymaVar.getClass();
                yaaVar = new yaa(ymaVar, t9bVar, (byte) 9);
                break;
            default:
                int[] iArr = yma.t2;
                yaaVar = new yaa(ymaVar, t9bVar, (byte) 9);
                break;
        }
        hl.e3(yaaVar, 100L);
    }
}
