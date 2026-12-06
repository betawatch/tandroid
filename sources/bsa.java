// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bsa {
    public static final bsa a;
    public static final bsa b;
    public static final /* synthetic */ bsa[] c;

    static {
        bsa bsaVar = new bsa("DEFAULT", 0);
        a = bsaVar;
        bsa bsaVar2 = new bsa("RECORDING", 1);
        b = bsaVar2;
        c = new bsa[]{bsaVar, bsaVar2};
    }

    public static bsa valueOf(String str) {
        return (bsa) Enum.valueOf(bsa.class, str);
    }

    public static bsa[] values() {
        return (bsa[]) c.clone();
    }
}
