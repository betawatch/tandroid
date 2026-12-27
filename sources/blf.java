// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class blf {
    public static final cy2 a = new cy2("COMPLETING_ALREADY", (byte) 3);
    public static final cy2 b = new cy2("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final cy2 c = new cy2("COMPLETING_RETRY", (byte) 3);
    public static final cy2 d = new cy2("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final cy2 e = new cy2("SEALED", (byte) 3);
    public static final k94 f = new k94(false);
    public static final k94 g = new k94(true);

    public static final Object a(Object obj) {
        m16 m16Var = obj instanceof m16 ? (m16) obj : null;
        return m16Var != null ? m16Var.a : obj;
    }
}
