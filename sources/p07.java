// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p07 {
    public final Object a;
    public final byte b;

    public p07(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof p17) {
            this.b = (byte) 2;
        } else {
            dc8.i();
            throw null;
        }
    }
}
