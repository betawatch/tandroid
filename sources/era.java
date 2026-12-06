// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class era {
    public static final era a;
    public static final era b;
    public static final /* synthetic */ era[] c;

    static {
        era eraVar = new era("GENERAL", 0);
        a = eraVar;
        era eraVar2 = new era("FALLBACK", 1);
        b = eraVar2;
        c = new era[]{eraVar, eraVar2};
    }

    public static era valueOf(String str) {
        return (era) Enum.valueOf(era.class, str);
    }

    public static era[] values() {
        return (era[]) c.clone();
    }
}
