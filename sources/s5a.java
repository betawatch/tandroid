// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s5a {
    public static final s5a a;
    public static final s5a b;
    public static final s5a c;
    public static final /* synthetic */ s5a[] d;

    static {
        s5a s5aVar = new s5a("HIGH", 0);
        a = s5aVar;
        s5a s5aVar2 = new s5a("MEDIUM", 1);
        b = s5aVar2;
        s5a s5aVar3 = new s5a("LOW", 2);
        c = s5aVar3;
        d = new s5a[]{s5aVar, s5aVar2, s5aVar3};
    }

    public static s5a valueOf(String str) {
        return (s5a) Enum.valueOf(s5a.class, str);
    }

    public static s5a[] values() {
        return (s5a[]) d.clone();
    }
}
