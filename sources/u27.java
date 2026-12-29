// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u27 {
    public final Object a;
    public final byte b;

    public u27(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof v37) {
            this.b = (byte) 2;
        } else {
            s98.d();
            throw null;
        }
    }
}
