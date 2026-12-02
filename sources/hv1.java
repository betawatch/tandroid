// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hv1 extends j11 {
    public final /* synthetic */ ld2 d;
    public final /* synthetic */ lv1 e;

    public hv1(lv1 lv1Var, ld2 ld2Var) {
        this.e = lv1Var;
        this.d = ld2Var;
    }

    @Override // j11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        ol.e3(new aq1(this.e.a, (byte) 7), 250L);
    }

    @Override // j11
    public final void d() {
        bw1 bw1Var = this.e.a;
        ld2 ld2Var = this.d;
        bw1Var.pc = ld2Var.getMessageObject().e1();
        bw1Var.qc = 2;
        bw1Var.rc = null;
        ld2Var.invalidate();
    }
}
