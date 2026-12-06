// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc b;

    public /* synthetic */ qc(rc rcVar, byte b) {
        this.a = b;
        this.b = rcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc rcVar = this.b;
        switch (b) {
            case 0:
                rcVar.invalidateSelf();
                break;
            case 1:
            default:
                rcVar.a();
                break;
        }
    }
}
