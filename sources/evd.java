// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class evd {
    public static final evd a;
    public static final /* synthetic */ evd[] b;

    static {
        evd evdVar = new evd("DEFAULT", 0);
        a = evdVar;
        b = new evd[]{evdVar, new evd("SIGNED", 1), new evd("FIXED", 2)};
    }

    public static evd[] values() {
        return (evd[]) b.clone();
    }
}
