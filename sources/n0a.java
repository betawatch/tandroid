// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n0a extends h2 {
    public static final /* synthetic */ fj4 n;
    public static final /* synthetic */ fj4 r;
    public static final /* synthetic */ fj4 s;
    public static final /* synthetic */ fj4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        bb4 bb4Var = new bb4(n0a.class, "SampleSizeBox.java");
        n = bb4Var.e(bb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        bb4Var.e(bb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        bb4Var.e(bb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = bb4Var.e(bb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        bb4Var.e(bb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = bb4Var.e(bb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = bb4Var.e(bb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = cze.g(byteBuffer);
        int a = l4e.a(cze.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = cze.g(byteBuffer);
            }
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt((int) this.e);
        if (this.e != 0) {
            byteBuffer.putInt(this.h);
            return;
        }
        byteBuffer.putInt(this.f.length);
        long[] jArr = this.f;
        for (long j : jArr) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e == 0 ? this.f.length << 2 : 0) + 12;
    }

    public final String toString() {
        mga b = bb4.b(w, this, this);
        xj9.a().getClass();
        xj9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        kq1.s(bb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        kq1.s(bb4.b(r, this, this));
        return xz6.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
