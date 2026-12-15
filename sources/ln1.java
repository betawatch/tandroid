// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m3a b;

    public /* synthetic */ ln1(m3a m3aVar, byte b) {
        this.a = b;
        this.b = m3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m3a m3aVar = this.b;
        switch (b) {
            case 0:
                if (!m3aVar.N) {
                    m3aVar.N = true;
                    m3aVar.a(new ln1(m3aVar, (byte) 2), false);
                    m3aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                m3aVar.dismiss();
                break;
            case 2:
                m3aVar.getClass();
                bm.f3(new ln1(m3aVar, (byte) 4));
                break;
            case 3:
                bm.f3(new ln1(m3aVar, (byte) 5));
                break;
            case 4:
                m3aVar.c();
                break;
            default:
                m3aVar.b();
                break;
        }
    }
}
