// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class fl0 extends zm6 {
    @Override // zm6
    public final void e(zm6 zm6Var) {
        if (zm6Var instanceof fl0) {
            this.b = zm6Var;
        } else {
            pf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
