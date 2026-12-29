// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qza b;
    public final /* synthetic */ int c;

    public /* synthetic */ pza(qza qzaVar, int i, byte b) {
        this.a = b;
        this.b = qzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        qza qzaVar = this.b;
        switch (b) {
            case 0:
                qzaVar.post(new pza(qzaVar, i, b2));
                break;
            default:
                if (i == qzaVar.h) {
                    qzaVar.f = false;
                    qzaVar.d = true;
                    qzaVar.b();
                    break;
                }
                break;
        }
    }
}
