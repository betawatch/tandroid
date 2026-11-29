// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hl0 extends yk6 {
    @Override // yk6
    public final void e(yk6 yk6Var) {
        if (yk6Var instanceof hl0) {
            this.b = yk6Var;
        } else {
            no5.i("Parent of block must also be block (can not be inline)");
        }
    }
}
