// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zfb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ jfb(zfb zfbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                zfbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!zfbVar.i && i2 == zfbVar.h) {
                    if (zfbVar.m == i) {
                        zfbVar.m = -1;
                    }
                    zfbVar.A = false;
                    zfbVar.o();
                    break;
                }
                break;
        }
    }
}
