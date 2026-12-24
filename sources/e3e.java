// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class e3e {
    public static final e36 a = new e36("COMPLETING_ALREADY", (byte) 2);
    public static final e36 b = new e36("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final e36 c = new e36("COMPLETING_RETRY", (byte) 2);
    public static final e36 d = new e36("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final e36 e = new e36("SEALED", (byte) 2);
    public static final r94 f = new r94(false);
    public static final r94 g = new r94(true);

    public static final Object a(Object obj) {
        w16 w16Var = obj instanceof w16 ? (w16) obj : null;
        return w16Var != null ? w16Var.a : obj;
    }
}
