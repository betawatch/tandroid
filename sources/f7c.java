// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f7c {
    public static final f7c a;
    public static final f7c b;
    public static final f7c c;
    public static final /* synthetic */ f7c[] d;

    static {
        f7c f7cVar = new f7c("TOP", 0);
        a = f7cVar;
        f7c f7cVar2 = new f7c("LEFT", 1);
        b = f7cVar2;
        f7c f7cVar3 = new f7c("BOTTOM", 2);
        c = f7cVar3;
        d = new f7c[]{f7cVar, f7cVar2, f7cVar3};
    }

    public static f7c valueOf(String str) {
        return (f7c) Enum.valueOf(f7c.class, str);
    }

    public static f7c[] values() {
        return (f7c[]) d.clone();
    }
}
