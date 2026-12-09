// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t9c {
    public static final t9c a;
    public static final t9c b;
    public static final t9c c;
    public static final /* synthetic */ t9c[] d;

    static {
        t9c t9cVar = new t9c("TOP", 0);
        a = t9cVar;
        t9c t9cVar2 = new t9c("LEFT", 1);
        b = t9cVar2;
        t9c t9cVar3 = new t9c("BOTTOM", 2);
        c = t9cVar3;
        d = new t9c[]{t9cVar, t9cVar2, t9cVar3};
    }

    public static t9c valueOf(String str) {
        return (t9c) Enum.valueOf(t9c.class, str);
    }

    public static t9c[] values() {
        return (t9c[]) d.clone();
    }
}
