// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mv9 extends h2 {
    public static final /* synthetic */ ui4 f;
    public static final /* synthetic */ ui4 h;
    public static final /* synthetic */ ui4 n;
    public List e;

    static {
        d94 d94Var = new d94(mv9.class, "SampleToChunkBox.java");
        f = d94Var.e(d94Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = d94Var.e(d94Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        d94Var.e(d94Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxd.a(wse.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new lv9(wse.g(byteBuffer), wse.g(byteBuffer), wse.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (lv9 lv9Var : this.e) {
            byteBuffer.putInt((int) lv9Var.a);
            byteBuffer.putInt((int) lv9Var.b);
            byteBuffer.putInt((int) lv9Var.c);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        i1d b = d94.b(n, this, this);
        je9.a().getClass();
        je9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
