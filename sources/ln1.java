// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j3a b;

    public /* synthetic */ ln1(j3a j3aVar, byte b) {
        this.a = b;
        this.b = j3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j3a j3aVar = this.b;
        switch (b) {
            case 0:
                if (!j3aVar.N) {
                    j3aVar.N = true;
                    j3aVar.a(new ln1(j3aVar, (byte) 2), false);
                    j3aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                j3aVar.dismiss();
                break;
            case 2:
                j3aVar.getClass();
                bm.f3(new ln1(j3aVar, (byte) 4));
                break;
            case 3:
                bm.f3(new ln1(j3aVar, (byte) 5));
                break;
            case 4:
                j3aVar.c();
                break;
            default:
                j3aVar.b();
                break;
        }
    }
}
