// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fpa b;

    public /* synthetic */ dpa(fpa fpaVar, byte b) {
        this.a = b;
        this.b = fpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.post(new dpa(fpaVar, b2));
                break;
            default:
                fpaVar.f0.N0 = true;
                fpaVar.L.clear();
                fpaVar.M.clear();
                fpaVar.N.clear();
                fpaVar.invalidate();
                break;
        }
    }
}
