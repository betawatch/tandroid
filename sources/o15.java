// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o15(q15 q15Var, boolean z, byte b) {
        this.a = b;
        this.b = q15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        q15 q15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    q15Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    q15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
