// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class heb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ keb b;

    public /* synthetic */ heb(keb kebVar, byte b) {
        this.a = b;
        this.b = kebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        keb kebVar = this.b;
        switch (b) {
            case 0:
                kebVar.u = false;
                kebVar.w = true;
                dv7.f(kebVar.c).k(dv7.C5, kebVar, Boolean.FALSE);
                break;
            case 1:
                kebVar.z = false;
                break;
            case 2:
                kebVar.k.clear();
                kebVar.d(true);
                break;
            default:
                dv7.f(kebVar.c).k(dv7.C5, kebVar);
                break;
        }
    }
}
