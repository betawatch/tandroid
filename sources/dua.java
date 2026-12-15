// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dua {
    public static final dua a;
    public static final dua b;
    public static final /* synthetic */ dua[] c;

    static {
        dua duaVar = new dua("DEFAULT", 0);
        a = duaVar;
        dua duaVar2 = new dua("RECORDING", 1);
        b = duaVar2;
        c = new dua[]{duaVar, duaVar2};
    }

    public static dua valueOf(String str) {
        return (dua) Enum.valueOf(dua.class, str);
    }

    public static dua[] values() {
        return (dua[]) c.clone();
    }
}
