// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i4c {
    public static final i4c a;
    public static final i4c b;
    public static final i4c c;
    public static final /* synthetic */ i4c[] d;

    static {
        i4c i4cVar = new i4c("TOP", 0);
        a = i4cVar;
        i4c i4cVar2 = new i4c("LEFT", 1);
        b = i4cVar2;
        i4c i4cVar3 = new i4c("BOTTOM", 2);
        c = i4cVar3;
        d = new i4c[]{i4cVar, i4cVar2, i4cVar3};
    }

    public static i4c valueOf(String str) {
        return (i4c) Enum.valueOf(i4c.class, str);
    }

    public static i4c[] values() {
        return (i4c[]) d.clone();
    }
}
