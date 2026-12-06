// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nha {
    public static final nha a;
    public static final nha b;
    public static final /* synthetic */ nha[] c;

    static {
        nha nhaVar = new nha("CRASHLYTICS", 0);
        a = nhaVar;
        nha nhaVar2 = new nha("PERFORMANCE", 1);
        b = nhaVar2;
        c = new nha[]{nhaVar, nhaVar2, new nha("MATT_SAYS_HI", 2)};
    }

    public static nha valueOf(String str) {
        return (nha) Enum.valueOf(nha.class, str);
    }

    public static nha[] values() {
        return (nha[]) c.clone();
    }
}
