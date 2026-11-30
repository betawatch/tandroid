// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class koa {
    public static final koa a;
    public static final koa b;
    public static final /* synthetic */ koa[] c;

    static {
        koa koaVar = new koa("DEFAULT", 0);
        a = koaVar;
        koa koaVar2 = new koa("RECORDING", 1);
        b = koaVar2;
        c = new koa[]{koaVar, koaVar2};
    }

    public static koa valueOf(String str) {
        return (koa) Enum.valueOf(koa.class, str);
    }

    public static koa[] values() {
        return (koa[]) c.clone();
    }
}
