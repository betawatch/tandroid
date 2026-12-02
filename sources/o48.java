// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class o48 implements wy2 {
    public final /* synthetic */ qo1 a;

    public o48(qo1 qo1Var) {
        this.a = qo1Var;
    }

    @Override // wy2
    public final jz2 getContext() {
        return x44.a;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof rj9;
        qo1 qo1Var = this.a;
        if (z) {
            qo1Var.a(null, ((rj9) obj).a);
        } else {
            qo1Var.a(obj, null);
        }
    }
}
