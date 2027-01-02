// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvb b;

    public /* synthetic */ lj1(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                d41.c0(bvbVar);
                break;
            default:
                if (bvbVar != null) {
                    d41.c0(bvbVar);
                    break;
                }
                break;
        }
    }
}
