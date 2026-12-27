// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eg8 implements p13 {
    public final /* synthetic */ hq1 a;

    public eg8(hq1 hq1Var) {
        this.a = hq1Var;
    }

    @Override // p13
    public final c23 getContext() {
        return p94.a;
    }

    @Override // p13
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ov9;
        hq1 hq1Var = this.a;
        if (z) {
            hq1Var.a(null, ((ov9) obj).a);
        } else {
            hq1Var.a(obj, null);
        }
    }
}
