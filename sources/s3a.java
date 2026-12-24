// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s3a extends h2 {
    public static final /* synthetic */ gm3 n;
    public static final /* synthetic */ gm3 r;
    public static final /* synthetic */ gm3 s;
    public static final /* synthetic */ gm3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        pb4 pb4Var = new pb4(s3a.class, "SampleSizeBox.java");
        n = pb4Var.e(pb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        pb4Var.e(pb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        pb4Var.e(pb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = pb4Var.e(pb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        pb4Var.e(pb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = pb4Var.e(pb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = q4f.g(byteBuffer);
        int a = v9e.a(q4f.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = q4f.g(byteBuffer);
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
        yja b = pb4.b(w, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        xr1.s(pb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        xr1.s(pb4.b(r, this, this));
        return j47.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
