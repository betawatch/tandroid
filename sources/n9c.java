// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n9c {
    public static final n9c a;
    public static final n9c b;
    public static final n9c c;
    public static final /* synthetic */ n9c[] d;

    static {
        n9c n9cVar = new n9c("TOP", 0);
        a = n9cVar;
        n9c n9cVar2 = new n9c("LEFT", 1);
        b = n9cVar2;
        n9c n9cVar3 = new n9c("BOTTOM", 2);
        c = n9cVar3;
        d = new n9c[]{n9cVar, n9cVar2, n9cVar3};
    }

    public static n9c valueOf(String str) {
        return (n9c) Enum.valueOf(n9c.class, str);
    }

    public static n9c[] values() {
        return (n9c[]) d.clone();
    }
}
