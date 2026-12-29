// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f07 extends g2 {
    public static final /* synthetic */ be3 H;
    public static final /* synthetic */ be3 I;
    public static final /* synthetic */ be3 J;
    public static final /* synthetic */ be3 K;
    public static final /* synthetic */ be3 L;
    public static final /* synthetic */ be3 M;
    public static final /* synthetic */ be3 s;
    public static final /* synthetic */ be3 w;
    public static final /* synthetic */ be3 x;
    public static final /* synthetic */ be3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        nc4 nc4Var = new nc4(f07.class, "MediaHeaderBox.java");
        s = nc4Var.e(nc4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = nc4Var.e(nc4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = nc4Var.e(nc4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = nc4Var.e(nc4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = nc4Var.e(nc4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = nc4Var.e(nc4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        nc4Var.e(nc4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = nc4Var.e(nc4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = nc4Var.e(nc4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = nc4Var.e(nc4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = fkh.b(ysh.h(byteBuffer));
            this.f = fkh.b(ysh.h(byteBuffer));
            this.h = ysh.g(byteBuffer);
            this.n = ysh.h(byteBuffer);
        } else {
            this.e = fkh.b(ysh.g(byteBuffer));
            this.f = fkh.b(ysh.g(byteBuffer));
            this.h = ysh.g(byteBuffer);
            this.n = ysh.g(byteBuffer);
        }
        int f = ysh.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        ysh.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(fkh.a(date));
            byteBuffer.putLong(fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) fkh.a(date));
            byteBuffer.putInt((int) fkh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length != 3) {
            ej6.j(zt6.o("\"", str, "\" language string isn't exactly 3 characters long!"));
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        fth.d(i, byteBuffer);
        fth.d(0, byteBuffer);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 4;
    }

    public final String toString() {
        zia b = nc4.b(M, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        oq1.q(nc4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        oq1.q(nc4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        oq1.q(nc4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        oq1.q(nc4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        oq1.q(nc4.b(H, this, this));
        return h50.k(sb, this.r, "]");
    }
}
