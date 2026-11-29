// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz7 b;
    public final /* synthetic */ ry c;

    public /* synthetic */ uz7(wz7 wz7Var, ry ryVar, byte b) {
        this.a = b;
        this.b = wz7Var;
        this.c = ryVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ry ryVar = this.c;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.p(ryVar, true);
                break;
            default:
                wz7Var.f.f(new uz7(wz7Var, ryVar, (byte) 0));
                break;
        }
    }
}
