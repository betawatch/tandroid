// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hld {
    public static final hld a;
    public static final /* synthetic */ hld[] b;

    static {
        hld hldVar = new hld("DEFAULT", 0);
        a = hldVar;
        b = new hld[]{hldVar, new hld("SIGNED", 1), new hld("FIXED", 2)};
    }

    public static hld[] values() {
        return (hld[]) b.clone();
    }
}
