// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d87 {
    public final Object a;
    public final byte b;

    public d87(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof e97) {
            this.b = (byte) 2;
        } else {
            qe8.d();
            throw null;
        }
    }
}
