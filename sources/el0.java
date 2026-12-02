// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class el0 extends ym6 {
    @Override // ym6
    public final void e(ym6 ym6Var) {
        if (ym6Var instanceof el0) {
            this.b = ym6Var;
        } else {
            of6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
