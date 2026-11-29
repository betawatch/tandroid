// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pk {
    public static final pk a;
    public static final pk b;
    public static final /* synthetic */ pk[] c;

    static {
        pk pkVar = new pk("STARS", 0);
        a = pkVar;
        pk pkVar2 = new pk("TON", 1);
        b = pkVar2;
        c = new pk[]{pkVar, pkVar2};
    }

    public static pk valueOf(String str) {
        return (pk) Enum.valueOf(pk.class, str);
    }

    public static pk[] values() {
        return (pk[]) c.clone();
    }
}
