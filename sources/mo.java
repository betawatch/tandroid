// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo b;

    public /* synthetic */ mo(vo voVar, byte b) {
        this.a = b;
        this.b = voVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo voVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = voVar.f;
                if (charSequence != null) {
                    voVar.c(charSequence, voVar.h, true);
                    voVar.f = null;
                    voVar.h = false;
                    break;
                }
                break;
            default:
                voVar.requestLayout();
                break;
        }
    }
}
