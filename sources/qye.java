// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qye implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vye b;

    public /* synthetic */ qye(vye vyeVar, byte b) {
        this.a = b;
        this.b = vyeVar;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        vye vyeVar = this.b;
        switch (b) {
            case 0:
                vyeVar.c.setScaleX(f);
                vyeVar.c.setScaleY(f);
                break;
            default:
                vyeVar.T = f2;
                break;
        }
    }
}
