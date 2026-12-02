// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ fm9(in9 in9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a2(this.c, this.d);
                break;
            default:
                this.b.m4(this.c, this.d);
                break;
        }
    }
}
