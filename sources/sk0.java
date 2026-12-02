// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
