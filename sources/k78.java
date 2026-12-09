// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k78 implements gz2 {
    public final /* synthetic */ dp1 a;

    public k78(dp1 dp1Var) {
        this.a = dp1Var;
    }

    @Override // gz2
    public final tz2 getContext() {
        return g54.a;
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof cm9;
        dp1 dp1Var = this.a;
        if (z) {
            dp1Var.a(null, ((cm9) obj).a);
        } else {
            dp1Var.a(obj, null);
        }
    }
}
