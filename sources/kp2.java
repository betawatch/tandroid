// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kp2 implements rl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ uv7 e;

    public /* synthetic */ kp2(uv7 uv7Var, ze zeVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.b = zeVar;
        this.c = j;
        this.d = z;
    }

    @Override // rl7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ze zeVar = this.b;
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                mp2 mp2Var = (mp2) uv7Var;
                zeVar.dismiss();
                if (j != 0) {
                    mp2Var.b = -j;
                    mp2Var.c = mp2Var.getMessagesController().O0(Long.valueOf(j));
                    mp2Var.i0(j2, z);
                    break;
                }
                break;
            default:
                tq2 tq2Var = (tq2) uv7Var;
                zeVar.dismiss();
                if (j != 0) {
                    tq2Var.B0(gj7.w1(tq2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
