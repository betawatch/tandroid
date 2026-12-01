// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tx9 extends h2 {
    public static final /* synthetic */ li4 n;
    public static final /* synthetic */ li4 r;
    public static final /* synthetic */ li4 s;
    public static final /* synthetic */ li4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        aa4 aa4Var = new aa4(tx9.class, "SampleSizeBox.java");
        n = aa4Var.e(aa4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        aa4Var.e(aa4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        aa4Var.e(aa4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = aa4Var.e(aa4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        aa4Var.e(aa4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = aa4Var.e(aa4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = xve.g(byteBuffer);
        int a = f1e.a(xve.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = xve.g(byteBuffer);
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
        e4d b = aa4.b(w, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        pp1.r(aa4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        pp1.r(aa4.b(r, this, this));
        return rw6.q(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
