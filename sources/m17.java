// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m17 {
    public final Object a;
    public final byte b;

    public m17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof m27) {
            this.b = (byte) 2;
        } else {
            id8.h();
            throw null;
        }
    }
}
