// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class im0 extends rq6 {
    @Override // rq6
    public final void e(rq6 rq6Var) {
        if (rq6Var instanceof im0) {
            this.b = rq6Var;
        } else {
            ej6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
