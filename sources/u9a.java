// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u9a extends g2 {
    public static final /* synthetic */ yo4 n;
    public static final /* synthetic */ yo4 r;
    public static final /* synthetic */ yo4 s;
    public static final /* synthetic */ yo4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        bg4 bg4Var = new bg4(u9a.class, "SampleSizeBox.java");
        n = bg4Var.e(bg4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        bg4Var.e(bg4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        bg4Var.e(bg4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = bg4Var.e(bg4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        bg4Var.e(bg4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = bg4Var.e(bg4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = owg.g(byteBuffer);
        int a = x1g.a(owg.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = owg.g(byteBuffer);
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
        e4f b = bg4.b(w, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        wr1.q(bg4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        wr1.q(bg4.b(r, this, this));
        return cz6.q(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
