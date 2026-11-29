// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sv9 extends h2 {
    public static final /* synthetic */ tk3 n;
    public static final /* synthetic */ tk3 r;
    public static final /* synthetic */ tk3 s;
    public static final /* synthetic */ tk3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        x94 x94Var = new x94(sv9.class, "SampleSizeBox.java");
        n = x94Var.e(x94Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        x94Var.e(x94Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        x94Var.e(x94Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = x94Var.e(x94Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        x94Var.e(x94Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = x94Var.e(x94Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = jte.g(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = jte.g(byteBuffer);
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
        t1d b = x94.b(w, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        bq1.r(x94.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        bq1.r(x94.b(r, this, this));
        return ow6.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
