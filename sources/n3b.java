// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n3b {
    public static final n3b a;
    public static final n3b b;
    public static final /* synthetic */ n3b[] c;

    static {
        n3b n3bVar = new n3b("DEFAULT", 0);
        a = n3bVar;
        n3b n3bVar2 = new n3b("RECORDING", 1);
        b = n3bVar2;
        c = new n3b[]{n3bVar, n3bVar2};
    }

    public static n3b valueOf(String str) {
        return (n3b) Enum.valueOf(n3b.class, str);
    }

    public static n3b[] values() {
        return (n3b[]) c.clone();
    }
}
