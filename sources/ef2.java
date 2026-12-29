// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ef2(mf2 mf2Var, long j, byte b) {
        this.a = b;
        this.b = mf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        mf2 mf2Var = this.b;
        switch (b) {
            case 0:
                mf2Var.n = j;
                mf2Var.r = true;
                mf2Var.l0();
                break;
            default:
                mf2Var.q0(j);
                break;
        }
    }
}
