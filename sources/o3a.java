// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o3a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr8 b;

    public /* synthetic */ o3a(qr8 qr8Var, byte b) {
        this.a = b;
        this.b = qr8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        qr8 qr8Var = this.b;
        switch (b) {
            case 0:
                ((y5a) qr8Var.b).i.post(new n5a(qr8Var, exc, (byte) 0));
                break;
            default:
                ((y5a) qr8Var.b).i.post(new n5a(qr8Var, exc, (byte) 1));
                break;
        }
    }
}
