// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class am2 extends g2 {
    public static final /* synthetic */ yo4 e;

    static {
        bg4 bg4Var = new bg4(am2.class, "ChunkOffsetBox.java");
        e = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        e4f b = bg4.b(e, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        xib xibVar = (xib) this;
        wr1.q(bg4.b(xib.h, xibVar, xibVar));
        return uwb.j(sb, xibVar.f.length, "]");
    }
}
