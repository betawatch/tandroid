// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class hk0 extends dk6 {
    @Override // dk6
    public final void e(dk6 dk6Var) {
        if (dk6Var instanceof hk0) {
            this.b = dk6Var;
        } else {
            kr5.i("Parent of block must also be block (can not be inline)");
        }
    }
}
