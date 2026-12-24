// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4d b;

    public /* synthetic */ m4d(n4d n4dVar, byte b) {
        this.a = b;
        this.b = n4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n4d n4dVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new m4d(n4dVar, (byte) 1));
                break;
            default:
                n4dVar.a();
                break;
        }
    }
}
