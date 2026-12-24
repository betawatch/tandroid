// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class chb implements hg4, o3b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ djb b;

    public /* synthetic */ chb(djb djbVar, byte b) {
        this.a = b;
        this.b = djbVar;
    }

    @Override // o3b
    public final int b() {
        return this.b.e0;
    }

    @Override // hg4
    public final void v0(float f, int i) {
        byte b = this.a;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        byte b = this.a;
        djb djbVar = this.b;
        switch (b) {
            case 0:
                djbVar.A1();
                break;
            case 1:
                djbVar.A1();
                break;
            default:
                djbVar.a0.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
