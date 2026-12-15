// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jqb extends h2 {
    public static final /* synthetic */ vl4 f;
    public static final /* synthetic */ vl4 h;
    public long[] e;

    static {
        pb4 pb4Var = new pb4(jqb.class, "SyncSampleBox.java");
        pb4Var.e(pb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = pb4Var.e(pb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = d6e.a(w0f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = w0f.g(byteBuffer);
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
        wha b = pb4.b(f, this, this);
        yk9.a().getClass();
        yk9.b(b);
        return ms9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
