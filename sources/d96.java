// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d96(f96 f96Var, boolean z, byte b) {
        this.a = b;
        this.b = f96Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        f96 f96Var = this.b;
        switch (b) {
            case 0:
                an.h3(new d96(f96Var, z, (byte) 1));
                break;
            default:
                f96Var.setJoinRequest(z);
                break;
        }
    }
}
