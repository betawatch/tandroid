// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class slb extends h2 {
    public static final /* synthetic */ li4 f;
    public static final /* synthetic */ li4 h;
    public long[] e;

    static {
        aa4 aa4Var = new aa4(slb.class, "SyncSampleBox.java");
        aa4Var.e(aa4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = aa4Var.e(aa4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f1e.a(xve.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = xve.g(byteBuffer);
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
        e4d b = aa4.b(f, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return nm9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
