// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u0a b;

    public /* synthetic */ t0a(u0a u0aVar, byte b) {
        this.a = b;
        this.b = u0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u0a u0aVar = this.b;
        switch (b) {
            case 0:
                u0aVar.dismiss();
                break;
            default:
                u0aVar.b();
                break;
        }
    }
}
