// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class amd {
    public static final amd a;
    public static final /* synthetic */ amd[] b;

    static {
        amd amdVar = new amd("DEFAULT", 0);
        a = amdVar;
        b = new amd[]{amdVar, new amd("SIGNED", 1), new amd("FIXED", 2)};
    }

    public static amd[] values() {
        return (amd[]) b.clone();
    }
}
