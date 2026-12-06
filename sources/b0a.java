// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b0a extends h2 {
    public static final /* synthetic */ xu4 n;
    public static final /* synthetic */ xu4 r;
    public static final /* synthetic */ xu4 s;
    public static final /* synthetic */ xu4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        ya4 ya4Var = new ya4(b0a.class, "SampleSizeBox.java");
        n = ya4Var.e(ya4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ya4Var.e(ya4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        ya4Var.e(ya4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = ya4Var.e(ya4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        ya4Var.e(ya4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = ya4Var.e(ya4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = ya4Var.e(ya4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = pye.g(byteBuffer);
        int a = z3e.a(pye.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = pye.g(byteBuffer);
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
        z6d b = ya4.b(w, this, this);
        bj9.a().getClass();
        bj9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        iq1.s(ya4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        iq1.s(ya4.b(r, this, this));
        return ez6.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
