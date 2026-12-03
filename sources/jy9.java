// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jy9 extends h2 {
    public static final /* synthetic */ gj4 n;
    public static final /* synthetic */ gj4 r;
    public static final /* synthetic */ gj4 s;
    public static final /* synthetic */ gj4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        va4 va4Var = new va4(jy9.class, "SampleSizeBox.java");
        n = va4Var.e(va4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        va4Var.e(va4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        va4Var.e(va4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = va4Var.e(va4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        va4Var.e(va4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = va4Var.e(va4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.g(byteBuffer);
        int a = e2e.a(uwe.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = uwe.g(byteBuffer);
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
        d5d b = va4.b(w, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        dq1.r(va4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        dq1.r(va4.b(r, this, this));
        return x07.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
