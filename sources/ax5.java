// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ax5 implements b69, fba {
    public final Object a;

    public /* synthetic */ ax5(Object obj) {
        this.a = obj;
    }

    public static ax5 a(Object obj) {
        if (obj != null) {
            return new ax5(obj);
        }
        bbd.f("instance cannot be null");
        return null;
    }

    @Override // c69
    public final Object get() {
        return this.a;
    }
}
