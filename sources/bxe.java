// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bxe implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxe b;

    public /* synthetic */ bxe(gxe gxeVar, byte b) {
        this.a = b;
        this.b = gxeVar;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        gxe gxeVar = this.b;
        switch (b) {
            case 0:
                gxeVar.c.setScaleX(f);
                gxeVar.c.setScaleY(f);
                break;
            default:
                gxeVar.T = f2;
                break;
        }
    }
}
