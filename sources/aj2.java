// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class aj2 extends h2 {
    public static final /* synthetic */ tk3 e;

    static {
        x94 x94Var = new x94(aj2.class, "ChunkOffsetBox.java");
        e = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        t1d b = x94.b(e, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        h3b h3bVar = (h3b) this;
        bq1.r(x94.b(h3b.h, h3bVar, h3bVar));
        return mk9.l(sb, h3bVar.f.length, "]");
    }
}
