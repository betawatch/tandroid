// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jre implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pre b;

    public /* synthetic */ jre(pre preVar, byte b) {
        this.a = b;
        this.b = preVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pre preVar = this.b;
        switch (b) {
            case 0:
                preVar.b(false);
                break;
            case 1:
                preVar.c();
                break;
            default:
                preVar.b(false);
                break;
        }
    }
}
