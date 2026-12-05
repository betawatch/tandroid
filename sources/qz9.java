// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qz9 extends h2 {
    public static final /* synthetic */ qj4 n;
    public static final /* synthetic */ qj4 r;
    public static final /* synthetic */ qj4 s;
    public static final /* synthetic */ qj4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ua4 ua4Var = new ua4(qz9.class, "SampleSizeBox.java");
        n = ua4Var.e(ua4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ua4Var.e(ua4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ua4Var.e(ua4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ua4Var.e(ua4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ua4Var.e(ua4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ua4Var.e(ua4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lye.g(byteBuffer);
        int a = u3e.a(lye.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = lye.g(byteBuffer);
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
        s6d b = ua4.b(w, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        cq1.s(ua4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        cq1.s(ua4.b(r, this, this));
        return wx6.q(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
