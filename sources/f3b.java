// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f3b {
    public static final f3b a;
    public static final f3b b;
    public static final /* synthetic */ f3b[] c;

    static {
        f3b f3bVar = new f3b("DEFAULT", 0);
        a = f3bVar;
        f3b f3bVar2 = new f3b("RECORDING", 1);
        b = f3bVar2;
        c = new f3b[]{f3bVar, f3bVar2};
    }

    public static f3b valueOf(String str) {
        return (f3b) Enum.valueOf(f3b.class, str);
    }

    public static f3b[] values() {
        return (f3b[]) c.clone();
    }
}
