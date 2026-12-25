// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class baa extends g2 {
    public static final /* synthetic */ sp4 n;
    public static final /* synthetic */ sp4 r;
    public static final /* synthetic */ sp4 s;
    public static final /* synthetic */ sp4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        hg4 hg4Var = new hg4(baa.class, "SampleSizeBox.java");
        n = hg4Var.e(hg4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        hg4Var.e(hg4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        hg4Var.e(hg4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = hg4Var.e(hg4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        hg4Var.e(hg4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = hg4Var.e(hg4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ldf.g(byteBuffer);
        int a = rie.a(ldf.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = ldf.g(byteBuffer);
            }
        }
    }

    @Override // g2, y1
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

    @Override // y1
    public final long getContentSize() {
        return (this.e == 0 ? this.f.length << 2 : 0) + 12;
    }

    public final String toString() {
        qqa b = hg4.b(w, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        bs1.q(hg4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        bs1.q(hg4.b(r, this, this));
        return jz6.q(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
