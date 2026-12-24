// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dqd {
    public static final dqd a;
    public static final /* synthetic */ dqd[] b;

    static {
        dqd dqdVar = new dqd("DEFAULT", 0);
        a = dqdVar;
        b = new dqd[]{dqdVar, new dqd("SIGNED", 1), new dqd("FIXED", 2)};
    }

    public static dqd[] values() {
        return (dqd[]) b.clone();
    }
}
