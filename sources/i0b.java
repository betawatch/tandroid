// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ i0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.V1();
                break;
            case 1:
                m2bVar.onBackPressed();
                break;
            default:
                new gi5(m2bVar.getContext()).show();
                break;
        }
    }
}
