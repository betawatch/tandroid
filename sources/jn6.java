// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jn6(rn6 rn6Var, int i, byte b) {
        this.a = b;
        this.b = rn6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rn6 rn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jn6(rn6Var, i, (byte) 1));
                break;
            case 1:
                rn6Var.z(i);
                break;
            default:
                rn6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
