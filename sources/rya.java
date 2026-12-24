// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ rya(a2b a2bVar, boolean z, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a2bVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    a2bVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
