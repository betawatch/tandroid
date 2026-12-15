// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class iqd {
    public static final bl9 a = new bl9("COMPLETING_ALREADY", (byte) 1);
    public static final bl9 b = new bl9("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final bl9 c = new bl9("COMPLETING_RETRY", (byte) 1);
    public static final bl9 d = new bl9("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final bl9 e = new bl9("SEALED", (byte) 1);
    public static final r54 f = new r54(false);
    public static final r54 g = new r54(true);

    public static final Object a(Object obj) {
        uv5 uv5Var = obj instanceof uv5 ? (uv5) obj : null;
        return uv5Var != null ? uv5Var.a : obj;
    }
}
