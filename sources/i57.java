// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i57 extends g2 {
    public static final /* synthetic */ yo4 H;
    public static final /* synthetic */ yo4 I;
    public static final /* synthetic */ yo4 J;
    public static final /* synthetic */ yo4 K;
    public static final /* synthetic */ yo4 L;
    public static final /* synthetic */ yo4 M;
    public static final /* synthetic */ yo4 s;
    public static final /* synthetic */ yo4 w;
    public static final /* synthetic */ yo4 x;
    public static final /* synthetic */ yo4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        bg4 bg4Var = new bg4(i57.class, "MediaHeaderBox.java");
        s = bg4Var.e(bg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = bg4Var.e(bg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = bg4Var.e(bg4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = bg4Var.e(bg4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = bg4Var.e(bg4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = bg4Var.e(bg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        bg4Var.e(bg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = bg4Var.e(bg4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = bg4Var.e(bg4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = bg4Var.e(bg4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = eog.b(owg.h(byteBuffer));
            this.f = eog.b(owg.h(byteBuffer));
            this.h = owg.g(byteBuffer);
            this.n = owg.h(byteBuffer);
        } else {
            this.e = eog.b(owg.g(byteBuffer));
            this.f = eog.b(owg.g(byteBuffer));
            this.h = owg.g(byteBuffer);
            this.n = owg.g(byteBuffer);
        }
        int f = owg.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        owg.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(eog.a(date));
            byteBuffer.putLong(eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) eog.a(date));
            byteBuffer.putInt((int) eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length != 3) {
            no6.j(cz6.n("\"", str, "\" language string isn't exactly 3 characters long!"));
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        swg.d(i, byteBuffer);
        swg.d(0, byteBuffer);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 4;
    }

    public final String toString() {
        e4f b = bg4.b(M, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        wr1.q(bg4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        wr1.q(bg4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        wr1.q(bg4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        wr1.q(bg4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        wr1.q(bg4.b(H, this, this));
        return w50.k(sb, this.r, "]");
    }
}
