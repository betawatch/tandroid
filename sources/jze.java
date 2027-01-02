// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class jze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sze b;

    public /* synthetic */ jze(sze szeVar, byte b) {
        this.a = b;
        this.b = szeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sze szeVar = this.b;
        switch (b) {
            case 0:
                szeVar.x();
                break;
            case 1:
                qze qzeVar = szeVar.Q;
                if (qzeVar != null) {
                    long j = qzeVar.a;
                    if (j > 0) {
                        szeVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                lze lzeVar = szeVar.a;
                if (lzeVar != null) {
                    lzeVar.X1();
                    break;
                }
                break;
            default:
                lze lzeVar2 = szeVar.a;
                if (lzeVar2 != null) {
                    lzeVar2.M();
                    break;
                }
                break;
        }
    }
}
