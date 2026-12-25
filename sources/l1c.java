// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l1c {
    public static final l1c a;
    public static final l1c b;
    public static final l1c c;
    public static final /* synthetic */ l1c[] d;

    static {
        l1c l1cVar = new l1c("LEFT", 0);
        a = l1cVar;
        l1c l1cVar2 = new l1c("CENTER", 1);
        b = l1cVar2;
        l1c l1cVar3 = new l1c("RIGHT", 2);
        c = l1cVar3;
        d = new l1c[]{l1cVar, l1cVar2, l1cVar3};
    }

    public static l1c valueOf(String str) {
        return (l1c) Enum.valueOf(l1c.class, str);
    }

    public static l1c[] values() {
        return (l1c[]) d.clone();
    }
}
