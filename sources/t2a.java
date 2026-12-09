// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t2a {
    public static final t2a a;
    public static final t2a b;
    public static final /* synthetic */ t2a[] c;

    static {
        t2a t2aVar = new t2a("LINE", 0);
        a = t2aVar;
        t2a t2aVar2 = new t2a("TAB", 1);
        b = t2aVar2;
        c = new t2a[]{t2aVar, t2aVar2};
    }

    public static t2a valueOf(String str) {
        return (t2a) Enum.valueOf(t2a.class, str);
    }

    public static t2a[] values() {
        return (t2a[]) c.clone();
    }
}
