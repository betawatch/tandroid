// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a3a {
    public static final a3a a;
    public static final a3a b;
    public static final /* synthetic */ a3a[] c;

    static {
        a3a a3aVar = new a3a("LINE", 0);
        a = a3aVar;
        a3a a3aVar2 = new a3a("TAB", 1);
        b = a3aVar2;
        c = new a3a[]{a3aVar, a3aVar2};
    }

    public static a3a valueOf(String str) {
        return (a3a) Enum.valueOf(a3a.class, str);
    }

    public static a3a[] values() {
        return (a3a[]) c.clone();
    }
}
