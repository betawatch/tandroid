// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1d b;
    public final /* synthetic */ int c;

    public /* synthetic */ v0d(a1d a1dVar, int i, byte b) {
        this.a = b;
        this.b = a1dVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a1d a1dVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new v0d(a1dVar, i, (byte) 2));
                break;
            case 1:
                bm.g3(new v0d(a1dVar, i, (byte) 3));
                break;
            case 2:
                a1dVar.c(i);
                break;
            default:
                a1dVar.a(i);
                break;
        }
    }
}
