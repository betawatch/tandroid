// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ hx9(ky9 ky9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b2(this.c, this.d);
                break;
            default:
                this.b.n4(this.c, this.d);
                break;
        }
    }
}
