// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i1a extends g2 {
    public static final /* synthetic */ ae3 f;
    public static final /* synthetic */ ae3 h;
    public static final /* synthetic */ ae3 n;
    public List e;

    static {
        mc4 mc4Var = new mc4(i1a.class, "SampleToChunkBox.java");
        f = mc4Var.e(mc4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = mc4Var.e(mc4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        mc4Var.e(mc4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = hug.a(lph.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new h1a(lph.g(byteBuffer), lph.g(byteBuffer), lph.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (h1a h1aVar : this.e) {
            byteBuffer.putInt((int) h1aVar.a);
            byteBuffer.putInt((int) h1aVar.b);
            byteBuffer.putInt((int) h1aVar.c);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        fha b = mc4.b(n, this, this);
        hk9.a().getClass();
        hk9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
