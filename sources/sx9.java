// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sx9 extends h2 {
    public static final /* synthetic */ mi4 n;
    public static final /* synthetic */ mi4 r;
    public static final /* synthetic */ mi4 s;
    public static final /* synthetic */ mi4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ba4 ba4Var = new ba4(sx9.class, "SampleSizeBox.java");
        n = ba4Var.e(ba4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ba4Var.e(ba4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ba4Var.e(ba4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ba4Var.e(ba4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ba4Var.e(ba4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ba4Var.e(ba4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wve.g(byteBuffer);
        int a = e1e.a(wve.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = wve.g(byteBuffer);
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
        d4d b = ba4.b(w, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        pp1.r(ba4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        pp1.r(ba4.b(r, this, this));
        return sw6.q(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
