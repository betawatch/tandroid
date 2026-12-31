// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qoa {
    public static final qoa a;
    public static final qoa b;
    public static final /* synthetic */ qoa[] c;

    static {
        qoa qoaVar = new qoa("ICON", 0);
        a = qoaVar;
        qoa qoaVar2 = new qoa("TEXT", 1);
        b = qoaVar2;
        c = new qoa[]{qoaVar, qoaVar2};
    }

    public static qoa valueOf(String str) {
        return (qoa) Enum.valueOf(qoa.class, str);
    }

    public static qoa[] values() {
        return (qoa[]) c.clone();
    }
}
