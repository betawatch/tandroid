// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class hn0 extends iw6 {
    @Override // iw6
    public final void e(iw6 iw6Var) {
        if (iw6Var instanceof hn0) {
            this.b = iw6Var;
        } else {
            to6.k("Parent of block must also be block (can not be inline)");
        }
    }
}
