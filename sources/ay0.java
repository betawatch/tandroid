// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ ay0(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.a(true);
                break;
            case 1:
                kraVar.a(true);
                break;
            case 2:
                if (!kraVar.I && kraVar.W) {
                    kraVar.c();
                    break;
                }
                break;
            default:
                kraVar.a(true);
                break;
        }
    }
}
