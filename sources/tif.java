// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zif b;

    public /* synthetic */ tif(zif zifVar, byte b) {
        this.a = b;
        this.b = zifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zif zifVar = this.b;
        switch (b) {
            case 0:
                zifVar.S1.O(true);
                break;
            default:
                zifVar.S1.O(false);
                break;
        }
    }
}
