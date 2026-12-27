// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bm2 extends g2 {
    public static final /* synthetic */ zo4 e;

    static {
        cg4 cg4Var = new cg4(bm2.class, "ChunkOffsetBox.java");
        e = cg4Var.e(cg4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        t5f b = cg4.b(e, this, this);
        lt9.a().getClass();
        lt9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        wjb wjbVar = (wjb) this;
        xr1.q(cg4.b(wjb.h, wjbVar, wjbVar));
        return ayb.j(sb, wjbVar.f.length, "]");
    }
}
