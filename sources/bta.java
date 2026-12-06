// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bta {
    public static final bta a;
    public static final bta b;
    public static final /* synthetic */ bta[] c;

    static {
        bta btaVar = new bta("ICON", 0);
        a = btaVar;
        bta btaVar2 = new bta("TEXT", 1);
        b = btaVar2;
        c = new bta[]{btaVar, btaVar2};
    }

    public static bta valueOf(String str) {
        return (bta) Enum.valueOf(bta.class, str);
    }

    public static bta[] values() {
        return (bta[]) c.clone();
    }
}
