// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ jxa(t0b t0bVar, boolean z, byte b) {
        this.a = b;
        this.b = t0bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        t0b t0bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t0bVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    t0bVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
