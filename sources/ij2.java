// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ij2 extends h2 {
    public static final /* synthetic */ gj4 e;

    static {
        va4 va4Var = new va4(ij2.class, "ChunkOffsetBox.java");
        e = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        d5d b = va4.b(e, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        f6b f6bVar = (f6b) this;
        cq1.r(va4.b(f6b.h, f6bVar, f6bVar));
        return dn9.l(sb, f6bVar.f.length, "]");
    }
}
