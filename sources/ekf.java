// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ekf {
    public static final ekf a;
    public static final /* synthetic */ ekf[] b;

    static {
        ekf ekfVar = new ekf("DEFAULT", 0);
        a = ekfVar;
        b = new ekf[]{ekfVar, new ekf("SIGNED", 1), new ekf("FIXED", 2)};
    }

    public static ekf[] values() {
        return (ekf[]) b.clone();
    }
}
