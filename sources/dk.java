// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dk {
    public static final dk a;
    public static final dk b;
    public static final /* synthetic */ dk[] c;

    static {
        dk dkVar = new dk("STARS", 0);
        a = dkVar;
        dk dkVar2 = new dk("TON", 1);
        b = dkVar2;
        c = new dk[]{dkVar, dkVar2};
    }

    public static dk valueOf(String str) {
        return (dk) Enum.valueOf(dk.class, str);
    }

    public static dk[] values() {
        return (dk[]) c.clone();
    }
}
