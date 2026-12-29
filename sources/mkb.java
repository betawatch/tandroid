// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class mkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    public /* synthetic */ mkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.j0(false);
                rlbVar.i2 = null;
                break;
            case 1:
                rlbVar.j0(false);
                rlbVar.i2 = null;
                break;
            default:
                rlbVar.T();
                break;
        }
    }
}
