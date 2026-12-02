// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dra {
    public static final dra a;
    public static final dra b;
    public static final /* synthetic */ dra[] c;

    static {
        dra draVar = new dra("GLASS", 0);
        a = draVar;
        dra draVar2 = new dra("ACCENT", 1);
        b = draVar2;
        c = new dra[]{draVar, draVar2};
    }

    public static dra valueOf(String str) {
        return (dra) Enum.valueOf(dra.class, str);
    }

    public static dra[] values() {
        return (dra[]) c.clone();
    }
}
