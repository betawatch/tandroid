// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kmb extends h2 {
    public static final /* synthetic */ fj4 f;
    public static final /* synthetic */ fj4 h;
    public long[] e;

    static {
        ua4 ua4Var = new ua4(kmb.class, "SyncSampleBox.java");
        ua4Var.e(ua4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ua4Var.e(ua4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = uwe.g(byteBuffer);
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
        c5d b = ua4.b(f, this, this);
        jh9.a().getClass();
        jh9.b(b);
        return cn9.l(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
