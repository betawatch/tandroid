// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class er1 extends j11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ld2 f;
    public final /* synthetic */ bw1 g;

    public /* synthetic */ er1(bw1 bw1Var, int i, ld2 ld2Var, byte b) {
        this.d = b;
        this.g = bw1Var;
        this.e = i;
        this.f = ld2Var;
    }

    @Override // j11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ol.e3(new ge((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    ol.e3(new ge((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    ol.e3(new ge((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // j11
    public final void d() {
        byte b = this.d;
        ld2 ld2Var = this.f;
        int i = this.e;
        bw1 bw1Var = this.g;
        switch (b) {
            case 0:
                bw1Var.pc = i;
                bw1Var.qc = 6;
                ld2Var.invalidate();
                break;
            case 1:
                bw1Var.pc = i;
                bw1Var.qc = 5;
                bw1Var.sc = null;
                ld2Var.invalidate();
                break;
            default:
                bw1Var.pc = i;
                bw1Var.qc = 7;
                ld2Var.invalidate();
                break;
        }
    }
}
