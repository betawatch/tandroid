// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t8c {
    public static final t8c a;
    public static final t8c b;
    public static final t8c c;
    public static final /* synthetic */ t8c[] d;

    static {
        t8c t8cVar = new t8c("TOP", 0);
        a = t8cVar;
        t8c t8cVar2 = new t8c("LEFT", 1);
        b = t8cVar2;
        t8c t8cVar3 = new t8c("BOTTOM", 2);
        c = t8cVar3;
        d = new t8c[]{t8cVar, t8cVar2, t8cVar3};
    }

    public static t8c valueOf(String str) {
        return (t8c) Enum.valueOf(t8c.class, str);
    }

    public static t8c[] values() {
        return (t8c[]) d.clone();
    }
}
