// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rj2 extends h2 {
    public static final /* synthetic */ so4 e;

    static {
        cb4 cb4Var = new cb4(rj2.class, "ChunkOffsetBox.java");
        e = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        uga b = cb4.b(e, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        y8b y8bVar = (y8b) this;
        nq1.s(cb4.b(y8b.h, y8bVar, y8bVar));
        return op9.l(sb, y8bVar.f.length, "]");
    }
}
