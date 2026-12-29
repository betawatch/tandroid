// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class crb extends g2 {
    public static final /* synthetic */ be3 f;
    public static final /* synthetic */ be3 h;
    public long[] e;

    static {
        nc4 nc4Var = new nc4(crb.class, "SyncSampleBox.java");
        nc4Var.e(nc4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = nc4Var.e(nc4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = zxg.a(ysh.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = ysh.g(byteBuffer);
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        zia b = nc4.b(f, this, this);
        zl9.a().getClass();
        zl9.b(b);
        return mob.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
