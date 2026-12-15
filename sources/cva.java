// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cva {
    public static final cva a;
    public static final cva b;
    public static final /* synthetic */ cva[] c;

    static {
        cva cvaVar = new cva("ICON", 0);
        a = cvaVar;
        cva cvaVar2 = new cva("TEXT", 1);
        b = cvaVar2;
        c = new cva[]{cvaVar, cvaVar2};
    }

    public static cva valueOf(String str) {
        return (cva) Enum.valueOf(cva.class, str);
    }

    public static cva[] values() {
        return (cva[]) c.clone();
    }
}
