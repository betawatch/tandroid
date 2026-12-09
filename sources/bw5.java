// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bw5 implements e59, caa {
    public final Object a;

    public /* synthetic */ bw5(Object obj) {
        this.a = obj;
    }

    public static bw5 a(Object obj) {
        if (obj != null) {
            return new bw5(obj);
        }
        c9d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (hsd.b == null) {
            hsd.b = new d50();
        }
        synchronized (hsd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // f59
    public final Object get() {
        return this.a;
    }
}
