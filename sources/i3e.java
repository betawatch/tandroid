// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i3e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j3e b;

    public /* synthetic */ i3e(j3e j3eVar, byte b) {
        this.a = b;
        this.b = j3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j3e j3eVar = this.b;
        switch (b) {
            case 0:
                j3eVar.F = null;
                if (j3eVar.G != -1) {
                    j3eVar.H.getNotificationCenter().j(j3eVar.G);
                    j3eVar.G = -1;
                    break;
                }
                break;
            default:
                j3eVar.F = null;
                if (j3eVar.G != -1) {
                    j3eVar.H.getNotificationCenter().j(j3eVar.G);
                    j3eVar.G = -1;
                    break;
                }
                break;
        }
    }
}
