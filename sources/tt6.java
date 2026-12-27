// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tt6(au6 au6Var, int i, byte b) {
        this.a = b;
        this.b = au6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        au6 au6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new tt6(au6Var, i, (byte) 1));
                break;
            case 1:
                au6Var.z(i);
                break;
            default:
                au6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
