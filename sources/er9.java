// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class er9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ er9(fs9 fs9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = fs9Var;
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
