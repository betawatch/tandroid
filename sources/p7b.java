// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p7b(e9b e9bVar, boolean z, byte b) {
        this.a = b;
        this.b = e9bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.V = null;
                e9bVar.e = false;
                e9bVar.p(z);
                break;
            case 1:
                e9bVar.d(z);
                break;
            default:
                if (!z) {
                    e9bVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
