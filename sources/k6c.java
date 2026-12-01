// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k6c {
    public static final k6c a;
    public static final k6c b;
    public static final k6c c;
    public static final /* synthetic */ k6c[] d;

    static {
        k6c k6cVar = new k6c("TOP", 0);
        a = k6cVar;
        k6c k6cVar2 = new k6c("LEFT", 1);
        b = k6cVar2;
        k6c k6cVar3 = new k6c("BOTTOM", 2);
        c = k6cVar3;
        d = new k6c[]{k6cVar, k6cVar2, k6cVar3};
    }

    public static k6c valueOf(String str) {
        return (k6c) Enum.valueOf(k6c.class, str);
    }

    public static k6c[] values() {
        return (k6c[]) d.clone();
    }
}
