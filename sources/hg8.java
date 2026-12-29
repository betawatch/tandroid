// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class hg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ hg8(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.dismiss();
                break;
            case 1:
                xjbVar.dismiss();
                break;
            default:
                xjbVar.onBackPressed();
                break;
        }
    }
}
