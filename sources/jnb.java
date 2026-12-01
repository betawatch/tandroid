// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jnb {
    public static final jnb a;
    public static final jnb b;
    public static final jnb c;
    public static final /* synthetic */ jnb[] d;

    static {
        jnb jnbVar = new jnb("LEFT", 0);
        a = jnbVar;
        jnb jnbVar2 = new jnb("CENTER", 1);
        b = jnbVar2;
        jnb jnbVar3 = new jnb("RIGHT", 2);
        c = jnbVar3;
        d = new jnb[]{jnbVar, jnbVar2, jnbVar3};
    }

    public static jnb valueOf(String str) {
        return (jnb) Enum.valueOf(jnb.class, str);
    }

    public static jnb[] values() {
        return (jnb[]) d.clone();
    }
}
