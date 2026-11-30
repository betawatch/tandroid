// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ci2 extends h2 {
    public static final /* synthetic */ yj3 e;

    static {
        f94 f94Var = new f94(ci2.class, "ChunkOffsetBox.java");
        e = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        a3d b = f94.b(e, this, this);
        qf9.a().getClass();
        qf9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        h4b h4bVar = (h4b) this;
        dp1.r(f94.b(h4b.h, h4bVar, h4bVar));
        return jl9.k(sb, h4bVar.f.length, "]");
    }
}
