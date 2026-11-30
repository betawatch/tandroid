// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uw9 extends h2 {
    public static final /* synthetic */ yj3 f;
    public static final /* synthetic */ yj3 h;
    public static final /* synthetic */ yj3 n;
    public List e;

    static {
        f94 f94Var = new f94(uw9.class, "SampleToChunkBox.java");
        f = f94Var.e(f94Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = f94Var.e(f94Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = f94Var.e(f94Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        f94Var.e(f94Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zzd.a(tue.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new tw9(tue.g(byteBuffer), tue.g(byteBuffer), tue.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (tw9 tw9Var : this.e) {
            byteBuffer.putInt((int) tw9Var.a);
            byteBuffer.putInt((int) tw9Var.b);
            byteBuffer.putInt((int) tw9Var.c);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        a3d b = f94.b(n, this, this);
        qf9.a().getClass();
        qf9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
