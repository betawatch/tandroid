// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n2 implements Runnable {
    public final u2 a;
    public final gc6 b;

    public n2(u2 u2Var, gc6 gc6Var) {
        this.a = u2Var;
        this.b = gc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (u2.f.b(this.a, this, u2.i(this.b))) {
                u2.f(this.a, false);
            }
        }
    }
}
