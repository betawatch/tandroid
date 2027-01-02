// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6f b;

    public /* synthetic */ f6f(g6f g6fVar, byte b) {
        this.a = b;
        this.b = g6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g6f g6fVar = this.b;
        switch (b) {
            case 0:
                g6fVar.F = null;
                if (g6fVar.G != -1) {
                    g6fVar.H.getNotificationCenter().j(g6fVar.G);
                    g6fVar.G = -1;
                    break;
                }
                break;
            default:
                g6fVar.F = null;
                if (g6fVar.G != -1) {
                    g6fVar.H.getNotificationCenter().j(g6fVar.G);
                    g6fVar.G = -1;
                    break;
                }
                break;
        }
    }
}
