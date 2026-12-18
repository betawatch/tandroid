// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class akc {
    public static final akc a;
    public static final akc b;
    public static final akc c;
    public static final /* synthetic */ akc[] d;

    static {
        akc akcVar = new akc("TOP", 0);
        a = akcVar;
        akc akcVar2 = new akc("LEFT", 1);
        b = akcVar2;
        akc akcVar3 = new akc("BOTTOM", 2);
        c = akcVar3;
        d = new akc[]{akcVar, akcVar2, akcVar3};
    }

    public static akc valueOf(String str) {
        return (akc) Enum.valueOf(akc.class, str);
    }

    public static akc[] values() {
        return (akc[]) d.clone();
    }
}
