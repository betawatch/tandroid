// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class p68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wkb b;

    public /* synthetic */ p68(wkb wkbVar, byte b) {
        this.a = b;
        this.b = wkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wkb wkbVar = this.b;
        switch (b) {
            case 0:
                g78 g78Var = wkbVar.U1;
                if (g78Var != null) {
                    g78Var.E0();
                    break;
                }
                break;
            default:
                wkbVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
