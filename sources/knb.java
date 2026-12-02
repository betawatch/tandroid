// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class knb {
    public static final knb a;
    public static final knb b;
    public static final knb c;
    public static final /* synthetic */ knb[] d;

    static {
        knb knbVar = new knb("LEFT", 0);
        a = knbVar;
        knb knbVar2 = new knb("CENTER", 1);
        b = knbVar2;
        knb knbVar3 = new knb("RIGHT", 2);
        c = knbVar3;
        d = new knb[]{knbVar, knbVar2, knbVar3};
    }

    public static knb valueOf(String str) {
        return (knb) Enum.valueOf(knb.class, str);
    }

    public static knb[] values() {
        return (knb[]) d.clone();
    }
}
