// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f5c {
    public static final f5c a;
    public static final f5c b;
    public static final f5c c;
    public static final /* synthetic */ f5c[] d;

    static {
        f5c f5cVar = new f5c("TOP", 0);
        a = f5cVar;
        f5c f5cVar2 = new f5c("LEFT", 1);
        b = f5cVar2;
        f5c f5cVar3 = new f5c("BOTTOM", 2);
        c = f5cVar3;
        d = new f5c[]{f5cVar, f5cVar2, f5cVar3};
    }

    public static f5c valueOf(String str) {
        return (f5c) Enum.valueOf(f5c.class, str);
    }

    public static f5c[] values() {
        return (f5c[]) d.clone();
    }
}
