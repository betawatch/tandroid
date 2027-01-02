// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dve b;

    public /* synthetic */ rl4(dve dveVar, byte b) {
        this.a = b;
        this.b = dveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dve dveVar = this.b;
        switch (b) {
            case 0:
                jq7.e().k(jq7.C4, dveVar, Boolean.TRUE, null, -1);
                break;
            default:
                dveVar.r();
                break;
        }
    }
}
