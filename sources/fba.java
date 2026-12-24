// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fba extends g2 {
    public static final /* synthetic */ up4 f;
    public static final /* synthetic */ up4 h;
    public static final /* synthetic */ up4 n;
    public List e;

    static {
        jg4 jg4Var = new jg4(fba.class, "SampleToChunkBox.java");
        f = jg4Var.e(jg4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = jg4Var.e(jg4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        jg4Var.e(jg4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zje.a(qef.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new eba(qef.g(byteBuffer), qef.g(byteBuffer), qef.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (eba ebaVar : this.e) {
            byteBuffer.putInt((int) ebaVar.a);
            byteBuffer.putInt((int) ebaVar.b);
            byteBuffer.putInt((int) ebaVar.c);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        qra b = jg4.b(n, this, this);
        st9.a().getClass();
        st9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
