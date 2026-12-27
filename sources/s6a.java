// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s6a {
    public static final s6a a;
    public static final s6a b;
    public static final s6a c;
    public static final /* synthetic */ s6a[] d;

    static {
        s6a s6aVar = new s6a("HIGH", 0);
        a = s6aVar;
        s6a s6aVar2 = new s6a("MEDIUM", 1);
        b = s6aVar2;
        s6a s6aVar3 = new s6a("LOW", 2);
        c = s6aVar3;
        d = new s6a[]{s6aVar, s6aVar2, s6aVar3};
    }

    public static s6a valueOf(String str) {
        return (s6a) Enum.valueOf(s6a.class, str);
    }

    public static s6a[] values() {
        return (s6a[]) d.clone();
    }
}
