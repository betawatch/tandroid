// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class al2 {
    public static final al2 a;
    public static final /* synthetic */ al2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    al2 EF0;

    static {
        al2 al2Var = new al2("UNKNOWN", 0);
        al2 al2Var2 = new al2("ANDROID_FIREBASE", 1);
        a = al2Var2;
        b = new al2[]{al2Var, al2Var2};
    }

    public static al2 valueOf(String str) {
        return (al2) Enum.valueOf(al2.class, str);
    }

    public static al2[] values() {
        return (al2[]) b.clone();
    }
}
