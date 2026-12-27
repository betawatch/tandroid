// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpb b;

    public /* synthetic */ jpb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mpb mpbVar = this.b;
        switch (b) {
            case 0:
                mpbVar.e();
                break;
            default:
                mpbVar.b();
                break;
        }
    }
}
