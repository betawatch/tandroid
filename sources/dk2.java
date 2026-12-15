// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class dk2 extends h2 {
    public static final /* synthetic */ xl4 e;

    static {
        rb4 rb4Var = new rb4(dk2.class, "ChunkOffsetBox.java");
        e = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        zha b = rb4.b(e, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        jab jabVar = (jab) this;
        ds1.s(rb4.b(jab.h, jabVar, jabVar));
        return ps9.k(sb, jabVar.f.length, "]");
    }
}
