// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ly6 {
    public final Object a;
    public final byte b;

    public ly6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof mz6) {
            this.b = (byte) 2;
        } else {
            af8.d();
            throw null;
        }
    }
}
