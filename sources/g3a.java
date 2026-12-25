// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class g3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3a b;

    public /* synthetic */ g3a(i3a i3aVar, byte b) {
        this.a = b;
        this.b = i3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i3a i3aVar = this.b;
        switch (b) {
            case 0:
                i3aVar.g(false);
                break;
            default:
                v28.f(i3aVar.c).k(v28.n5, new Object[0]);
                break;
        }
    }
}
