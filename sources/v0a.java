// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v0a {
    public static final v0a a;
    public static final v0a b;
    public static final v0a c;
    public static final /* synthetic */ v0a[] d;

    static {
        v0a v0aVar = new v0a("NETWORK_UNMETERED", 0);
        a = v0aVar;
        v0a v0aVar2 = new v0a("DEVICE_IDLE", 1);
        b = v0aVar2;
        v0a v0aVar3 = new v0a("DEVICE_CHARGING", 2);
        c = v0aVar3;
        d = new v0a[]{v0aVar, v0aVar2, v0aVar3};
    }

    public static v0a valueOf(String str) {
        return (v0a) Enum.valueOf(v0a.class, str);
    }

    public static v0a[] values() {
        return (v0a[]) d.clone();
    }
}
