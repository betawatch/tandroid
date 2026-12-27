// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sy9(uz9 uz9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                break;
            default:
                this.b.p4(this.c, this.d);
                break;
        }
    }
}
