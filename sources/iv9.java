// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iv9 extends h2 {
    public static final /* synthetic */ ui4 n;
    public static final /* synthetic */ ui4 r;
    public static final /* synthetic */ ui4 s;
    public static final /* synthetic */ ui4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        d94 d94Var = new d94(iv9.class, "SampleSizeBox.java");
        n = d94Var.e(d94Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        d94Var.e(d94Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        d94Var.e(d94Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = d94Var.e(d94Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        d94Var.e(d94Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = d94Var.e(d94Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = d94Var.e(d94Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wse.g(byteBuffer);
        int a = zxd.a(wse.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = wse.g(byteBuffer);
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
        i1d b = d94.b(w, this, this);
        je9.a().getClass();
        je9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        dp1.r(d94.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        dp1.r(d94.b(r, this, this));
        return uv6.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
