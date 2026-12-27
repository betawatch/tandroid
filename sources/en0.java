// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class en0 extends cw6 {
    @Override // cw6
    public final void e(cw6 cw6Var) {
        if (cw6Var instanceof en0) {
            this.b = cw6Var;
        } else {
            no6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
