// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class c2 implements fz2 {
    public final gz2 a;

    public c2(gz2 gz2Var) {
        this.a = gz2Var;
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    @Override // hz2
    public fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override // fz2
    public final gz2 getKey() {
        return this.a;
    }

    @Override // hz2
    public hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }
}
