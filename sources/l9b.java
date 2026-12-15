// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bab b;

    public /* synthetic */ l9b(bab babVar, byte b) {
        this.a = b;
        this.b = babVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bab babVar = this.b;
        switch (b) {
            case 0:
                babVar.J1 = true;
                babVar.z0(null);
                bm.g3(new l9b(babVar, (byte) 1), 240L);
                break;
            case 1:
                babVar.dismiss();
                break;
            default:
                q9b q9bVar = babVar.o1;
                q9bVar.G = false;
                q9bVar.invalidate();
                break;
        }
    }
}
