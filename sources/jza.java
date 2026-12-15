// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lza b;
    public final /* synthetic */ int c;

    public /* synthetic */ jza(lza lzaVar, int i, byte b) {
        this.a = b;
        this.b = lzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        lza lzaVar = this.b;
        switch (b) {
            case 0:
                lzaVar.post(new jza(lzaVar, i, b2));
                break;
            default:
                if (i == lzaVar.h) {
                    lzaVar.f = false;
                    lzaVar.d = true;
                    lzaVar.b();
                    break;
                }
                break;
        }
    }
}
