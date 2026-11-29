// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uo2 implements ih7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kp7 e;

    public /* synthetic */ uo2(kp7 kp7Var, ie ieVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = kp7Var;
        this.b = ieVar;
        this.c = j;
        this.d = z;
    }

    @Override // ih7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ie ieVar = this.b;
        kp7 kp7Var = this.e;
        switch (b) {
            case 0:
                wo2 wo2Var = (wo2) kp7Var;
                ieVar.dismiss();
                if (j != 0) {
                    wo2Var.b = -j;
                    wo2Var.c = wo2Var.getMessagesController().N0(Long.valueOf(j));
                    wo2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                dq2 dq2Var = (dq2) kp7Var;
                ieVar.dismiss();
                if (j != 0) {
                    dq2Var.G0(ye7.t1(dq2Var.a).N0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
