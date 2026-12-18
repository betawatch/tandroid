// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class gl2 extends g2 {
    public static final /* synthetic */ br4 e;

    static {
        ff4 ff4Var = new ff4(gl2.class, "ChunkOffsetBox.java");
        e = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        zpa b = ff4.b(e, this, this);
        as9.a().getClass();
        as9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        fib fibVar = (fib) this;
        fr1.q(ff4.b(fib.h, fibVar, fibVar));
        return cyb.h(sb, fibVar.f.length, "]");
    }
}
