// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b3a extends g2 {
    public static final /* synthetic */ be3 f;
    public static final /* synthetic */ be3 h;
    public static final /* synthetic */ be3 n;
    public List e;

    static {
        nc4 nc4Var = new nc4(b3a.class, "SampleToChunkBox.java");
        f = nc4Var.e(nc4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = nc4Var.e(nc4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        nc4Var.e(nc4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxg.a(ysh.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new a3a(ysh.g(byteBuffer), ysh.g(byteBuffer), ysh.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (a3a a3aVar : this.e) {
            byteBuffer.putInt((int) a3aVar.a);
            byteBuffer.putInt((int) a3aVar.b);
            byteBuffer.putInt((int) a3aVar.c);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        zia b = nc4.b(n, this, this);
        zl9.a().getClass();
        zl9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
