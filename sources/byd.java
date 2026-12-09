// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class byd {
    public static final byd a;
    public static final /* synthetic */ byd[] b;

    static {
        byd bydVar = new byd("DEFAULT", 0);
        a = bydVar;
        b = new byd[]{bydVar, new byd("SIGNED", 1), new byd("FIXED", 2)};
    }

    public static byd[] values() {
        return (byd[]) b.clone();
    }
}
