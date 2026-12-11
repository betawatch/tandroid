// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rj2 extends h2 {
    public static final /* synthetic */ fj4 e;

    static {
        bb4 bb4Var = new bb4(rj2.class, "ChunkOffsetBox.java");
        e = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        mga b = bb4.b(e, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        t8b t8bVar = (t8b) this;
        kq1.s(bb4.b(t8b.h, t8bVar, t8bVar));
        return gp9.l(sb, t8bVar.f.length, "]");
    }
}
