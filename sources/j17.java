// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j17 {
    public final Object a;
    public final byte b;

    public j17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof j27) {
            this.b = (byte) 2;
        } else {
            fd8.h();
            throw null;
        }
    }
}
