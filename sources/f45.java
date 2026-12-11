// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class f45 {
    public static final f45 b = new f45(-1);
    public final int a;

    public f45(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            ih6.i("height must be positive or -1");
            throw null;
        }
    }
}
