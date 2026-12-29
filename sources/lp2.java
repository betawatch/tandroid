// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lp2 implements wm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ax7 e;

    public /* synthetic */ lp2(ax7 ax7Var, ze zeVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ax7Var;
        this.b = zeVar;
        this.c = j;
        this.d = z;
    }

    @Override // wm7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ze zeVar = this.b;
        ax7 ax7Var = this.e;
        switch (b) {
            case 0:
                np2 np2Var = (np2) ax7Var;
                zeVar.dismiss();
                if (j != 0) {
                    np2Var.b = -j;
                    np2Var.c = np2Var.getMessagesController().O0(Long.valueOf(j));
                    np2Var.i0(j2, z);
                    break;
                }
                break;
            default:
                uq2 uq2Var = (uq2) ax7Var;
                zeVar.dismiss();
                if (j != 0) {
                    uq2Var.B0(mk7.w1(uq2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
