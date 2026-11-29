// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zla b;
    public final /* synthetic */ int c;

    public /* synthetic */ eia(zla zlaVar, int i, byte b) {
        this.a = b;
        this.b = zlaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                zlaVar.U0(i, zlaVar.m1, zlaVar.y1);
                break;
            case 1:
                zlaVar.n1(i, false);
                break;
            case 2:
                zlaVar.o1(i);
                break;
            case 3:
                zlaVar.V0(i, zlaVar.m1, zlaVar.y1);
                break;
            default:
                zlaVar.o1(i);
                break;
        }
    }
}
