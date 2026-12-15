// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k3a b;

    public /* synthetic */ ln1(k3a k3aVar, byte b) {
        this.a = b;
        this.b = k3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k3a k3aVar = this.b;
        switch (b) {
            case 0:
                if (!k3aVar.N) {
                    k3aVar.N = true;
                    k3aVar.a(new ln1(k3aVar, (byte) 2), false);
                    k3aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                k3aVar.dismiss();
                break;
            case 2:
                k3aVar.getClass();
                bm.f3(new ln1(k3aVar, (byte) 4));
                break;
            case 3:
                bm.f3(new ln1(k3aVar, (byte) 5));
                break;
            case 4:
                k3aVar.c();
                break;
            default:
                k3aVar.b();
                break;
        }
    }
}
