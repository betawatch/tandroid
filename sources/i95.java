// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class i95 {
    public static final i95 b = new i95(-1);
    public final int a;

    public i95(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            nn6.k("height must be positive or -1");
            throw null;
        }
    }
}
