// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class nj2 extends h2 {
    public static final /* synthetic */ xu4 e;

    static {
        ya4 ya4Var = new ya4(nj2.class, "ChunkOffsetBox.java");
        e = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        z6d b = ya4.b(e, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        c8b c8bVar = (c8b) this;
        iq1.s(ya4.b(c8b.h, c8bVar, c8bVar));
        return to9.l(sb, c8bVar.f.length, "]");
    }
}
