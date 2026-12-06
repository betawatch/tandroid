// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dkd {
    public static final dkd a;
    public static final /* synthetic */ dkd[] b;

    static {
        dkd dkdVar = new dkd("DEFAULT", 0);
        a = dkdVar;
        b = new dkd[]{dkdVar, new dkd("SIGNED", 1), new dkd("FIXED", 2)};
    }

    public static dkd[] values() {
        return (dkd[]) b.clone();
    }
}
