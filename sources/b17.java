// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b17 {
    public final Object a;
    public final byte b;

    public b17(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof b27) {
            this.b = (byte) 2;
        } else {
            mc8.i();
            throw null;
        }
    }
}
