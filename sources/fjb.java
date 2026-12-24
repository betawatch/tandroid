// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wjb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ fjb(wjb wjbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = wjbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                wjbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!wjbVar.i && i2 == wjbVar.h) {
                    if (wjbVar.m == i) {
                        wjbVar.m = -1;
                    }
                    wjbVar.A = false;
                    wjbVar.o();
                    break;
                }
                break;
        }
    }
}
