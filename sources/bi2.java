// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class bi2 extends h2 {
    public static final /* synthetic */ ui4 e;

    static {
        d94 d94Var = new d94(bi2.class, "ChunkOffsetBox.java");
        e = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        i1d b = d94.b(e, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        b3b b3bVar = (b3b) this;
        dp1.r(d94.b(b3b.h, b3bVar, b3bVar));
        return ck9.l(sb, b3bVar.f.length, "]");
    }
}
