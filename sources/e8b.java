// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8b b;
    public final /* synthetic */ int c;

    public /* synthetic */ e8b(f8b f8bVar, int i, byte b) {
        this.a = b;
        this.b = f8bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        f8b f8bVar = this.b;
        switch (b) {
            case 0:
                f8bVar.post(new e8b(f8bVar, i, b2));
                break;
            default:
                if (i == f8bVar.h) {
                    f8bVar.f = false;
                    f8bVar.d = true;
                    f8bVar.b();
                    break;
                }
                break;
        }
    }
}
