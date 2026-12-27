// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ef8 implements o13 {
    public final /* synthetic */ gq1 a;

    public ef8(gq1 gq1Var) {
        this.a = gq1Var;
    }

    @Override // o13
    public final b23 getContext() {
        return o94.a;
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof pu9;
        gq1 gq1Var = this.a;
        if (z) {
            gq1Var.a(null, ((pu9) obj).a);
        } else {
            gq1Var.a(obj, null);
        }
    }
}
