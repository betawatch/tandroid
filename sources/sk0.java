// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class sk0 extends fm6 {
    @Override // fm6
    public final void e(fm6 fm6Var) {
        if (fm6Var instanceof sk0) {
            this.b = fm6Var;
        } else {
            ue6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
