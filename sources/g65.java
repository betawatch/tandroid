// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class g65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ g65(fkc fkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                fkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                fkcVar.a(null, exc.getMessage());
                break;
            default:
                fkcVar.a(null, exc.getMessage());
                break;
        }
    }
}
