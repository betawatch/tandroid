// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f96 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e96(f96 f96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = f96Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        f96 f96Var = this.b;
        switch (b) {
            case 0:
                an.h3(new e96(f96Var, z2, z, (byte) 1));
                break;
            default:
                f96Var.setJoinRequest(z2);
                f96Var.setJoinToSend(z);
                break;
        }
    }
}
