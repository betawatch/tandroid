// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fz6 {
    public final Object a;
    public final byte b;

    public fz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof g07) {
            this.b = (byte) 2;
        } else {
            zf8.d();
            throw null;
        }
    }
}
