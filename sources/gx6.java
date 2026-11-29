// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gx6 {
    public final Object a;
    public final byte b;

    public gx6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof gy6) {
            this.b = (byte) 2;
        } else {
            vr8.c();
            throw null;
        }
    }
}
