// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mi6(vi6 vi6Var, int i, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new mi6(vi6Var, i, (byte) 1));
                break;
            case 1:
                vi6Var.z(i);
                break;
            default:
                vi6Var.f.f[i].D(1.0f);
                break;
        }
    }
}
