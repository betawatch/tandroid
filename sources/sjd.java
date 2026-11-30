// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class sjd {
    public static final sy5 a = new sy5("COMPLETING_ALREADY", (byte) 1);
    public static final sy5 b = new sy5("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final sy5 c = new sy5("COMPLETING_RETRY", (byte) 1);
    public static final sy5 d = new sy5("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final sy5 e = new sy5("SEALED", (byte) 1);
    public static final c34 f = new c34(false);
    public static final c34 g = new c34(true);

    public static final Object a(Object obj) {
        lr5 lr5Var = obj instanceof lr5 ? (lr5) obj : null;
        return lr5Var != null ? lr5Var.a : obj;
    }
}
