// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ uoa(rsa rsaVar, int i, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                rsaVar.Y0(i, rsaVar.m1, rsaVar.y1);
                break;
            case 1:
                rsaVar.r1(i, false);
                break;
            case 2:
                rsaVar.s1(i);
                break;
            case 3:
                rsaVar.Z0(i, rsaVar.m1, rsaVar.y1);
                break;
            default:
                rsaVar.s1(i);
                break;
        }
    }
}
