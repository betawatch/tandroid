// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class chb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uhb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ chb(uhb uhbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = uhbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                uhbVar.g(i2 + 1, i + 1);
                break;
            default:
                if (!uhbVar.i && i2 == uhbVar.h) {
                    if (uhbVar.m == i) {
                        uhbVar.m = -1;
                    }
                    uhbVar.A = false;
                    uhbVar.q();
                    break;
                }
                break;
        }
    }
}
