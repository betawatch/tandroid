// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ts1 extends e07 {
    public final /* synthetic */ bw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(bw1 bw1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = bw1Var;
    }

    @Override // e07
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
