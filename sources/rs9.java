// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rs9 extends g2 {
    public static final /* synthetic */ ya3 n;
    public static final /* synthetic */ ya3 r;
    public static final /* synthetic */ ya3 s;
    public static final /* synthetic */ ya3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        u84 u84Var = new u84(rs9.class, "SampleSizeBox.java");
        n = u84Var.e(u84Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        u84Var.e(u84Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        u84Var.e(u84Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = u84Var.e(u84Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        u84Var.e(u84Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = u84Var.e(u84Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = l1i.g(byteBuffer);
        int a = i7h.a(l1i.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = l1i.g(byteBuffer);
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
        m7g b = u84.b(w, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        op1.q(u84.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        op1.q(u84.b(r, this, this));
        return tm6.s(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
