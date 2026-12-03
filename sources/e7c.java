// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e7c {
    public static final e7c a;
    public static final e7c b;
    public static final e7c c;
    public static final /* synthetic */ e7c[] d;

    static {
        e7c e7cVar = new e7c("TOP", 0);
        a = e7cVar;
        e7c e7cVar2 = new e7c("LEFT", 1);
        b = e7cVar2;
        e7c e7cVar3 = new e7c("BOTTOM", 2);
        c = e7cVar3;
        d = new e7c[]{e7cVar, e7cVar2, e7cVar3};
    }

    public static e7c valueOf(String str) {
        return (e7c) Enum.valueOf(e7c.class, str);
    }

    public static e7c[] values() {
        return (e7c[]) d.clone();
    }
}
