// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class id1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ id1(jd1 jd1Var, boolean z, byte b) {
        this.a = b;
        this.b = jd1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    jd1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    jd1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
