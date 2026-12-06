// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ixd {
    public static final ixd a;
    public static final /* synthetic */ ixd[] b;

    static {
        ixd ixdVar = new ixd("DEFAULT", 0);
        a = ixdVar;
        b = new ixd[]{ixdVar, new ixd("SIGNED", 1), new ixd("FIXED", 2)};
    }

    public static ixd[] values() {
        return (ixd[]) b.clone();
    }
}
