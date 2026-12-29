// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ula b;

    public /* synthetic */ jla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                ulaVar.k0();
                break;
            case 1:
                f21.u(ulaVar.getParentActivity(), fj6.M0(2131752077, null));
                break;
            default:
                ulaVar.c.j3.O(true);
                break;
        }
    }
}
