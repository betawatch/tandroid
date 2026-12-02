// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ j28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.c = null;
                yt8 yt8Var = m28Var.a;
                if (yt8Var != null) {
                    yt8Var.Z();
                    break;
                }
                break;
            default:
                m28Var.b();
                break;
        }
    }
}
