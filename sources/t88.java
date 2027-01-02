// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7b b;

    public /* synthetic */ t88(j7b j7bVar, byte b) {
        this.a = b;
        this.b = j7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j7b j7bVar = this.b;
        switch (b) {
            case 0:
                j7bVar.dismiss();
                break;
            case 1:
                j7bVar.dismiss();
                break;
            default:
                j7bVar.onBackPressed();
                break;
        }
    }
}
