// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9c b;

    public /* synthetic */ r9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                s9cVar.F = null;
                if (s9cVar.G != -1) {
                    s9cVar.H.getNotificationCenter().j(s9cVar.G);
                    s9cVar.G = -1;
                    break;
                }
                break;
            default:
                s9cVar.F = null;
                if (s9cVar.G != -1) {
                    s9cVar.H.getNotificationCenter().j(s9cVar.G);
                    s9cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
