// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
