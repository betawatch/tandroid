// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u9 implements t39, h9a {
    public final Object a;

    public /* synthetic */ u9(Object obj) {
        this.a = obj;
    }

    public static u9 a(Object obj) {
        if (obj != null) {
            return new u9(obj);
        }
        i8d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (prd.b == null) {
            prd.b = new y40();
        }
        synchronized (prd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // u39
    public final Object get() {
        return this.a;
    }
}
