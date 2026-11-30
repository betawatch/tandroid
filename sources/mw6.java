// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mw6 {
    public final Object a;
    public final byte b;

    public mw6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof nx6) {
            this.b = (byte) 2;
        } else {
            q09.c();
            throw null;
        }
    }
}
