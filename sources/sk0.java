// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class sk0 extends em6 {
    @Override // em6
    public final void e(em6 em6Var) {
        if (em6Var instanceof sk0) {
            this.b = em6Var;
        } else {
            te6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
