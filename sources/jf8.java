// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jf8 implements v13 {
    public final /* synthetic */ lq1 a;

    public jf8(lq1 lq1Var) {
        this.a = lq1Var;
    }

    @Override // v13
    public final i23 getContext() {
        return t94.a;
    }

    @Override // v13
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof tu9;
        lq1 lq1Var = this.a;
        if (z) {
            lq1Var.a(null, ((tu9) obj).a);
        } else {
            lq1Var.a(obj, null);
        }
    }
}
