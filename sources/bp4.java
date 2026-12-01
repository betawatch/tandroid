// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bp4 implements mo4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd9 b;

    public /* synthetic */ bp4(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override // mo4
    public final Object c(Object obj, dy2 dy2Var) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        switch (b) {
            case 0:
                jd9Var.a = obj;
                throw new j1(this);
            default:
                jd9Var.a = obj;
                throw new j1(this);
        }
    }
}
