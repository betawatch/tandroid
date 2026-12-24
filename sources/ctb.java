// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ctb extends h2 {
    public static final /* synthetic */ gm3 f;
    public static final /* synthetic */ gm3 h;
    public long[] e;

    static {
        pb4 pb4Var = new pb4(ctb.class, "SyncSampleBox.java");
        pb4Var.e(pb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = pb4Var.e(pb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = v9e.a(p4f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = p4f.g(byteBuffer);
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        yja b = pb4.b(f, this, this);
        ym9.a().getClass();
        ym9.b(b);
        return nu9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
