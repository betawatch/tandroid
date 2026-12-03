// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class my9 extends h2 {
    public static final /* synthetic */ fj4 f;
    public static final /* synthetic */ fj4 h;
    public static final /* synthetic */ fj4 n;
    public List e;

    static {
        ua4 ua4Var = new ua4(my9.class, "SampleToChunkBox.java");
        f = ua4Var.e(ua4Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = ua4Var.e(ua4Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new ly9(uwe.g(byteBuffer), uwe.g(byteBuffer), uwe.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (ly9 ly9Var : this.e) {
            byteBuffer.putInt((int) ly9Var.a);
            byteBuffer.putInt((int) ly9Var.b);
            byteBuffer.putInt((int) ly9Var.c);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        c5d b = ua4.b(n, this, this);
        jh9.a().getClass();
        jh9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
