// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxe b;

    public /* synthetic */ sxe(vxe vxeVar, byte b) {
        this.a = b;
        this.b = vxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vxe vxeVar = this.b;
        switch (b) {
            case 0:
                vxeVar.performClick();
                break;
            default:
                vxeVar.h.invalidate();
                vxeVar.n.invalidate();
                vxeVar.e.invalidate();
                break;
        }
    }
}
