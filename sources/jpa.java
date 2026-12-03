// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jpa {
    public static final jpa a;
    public static final jpa b;
    public static final /* synthetic */ jpa[] c;

    static {
        jpa jpaVar = new jpa("GENERAL", 0);
        a = jpaVar;
        jpa jpaVar2 = new jpa("FALLBACK", 1);
        b = jpaVar2;
        c = new jpa[]{jpaVar, jpaVar2};
    }

    public static jpa valueOf(String str) {
        return (jpa) Enum.valueOf(jpa.class, str);
    }

    public static jpa[] values() {
        return (jpa[]) c.clone();
    }
}
