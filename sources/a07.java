// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a07 extends h2 {
    public static final /* synthetic */ gm3 E;
    public static final /* synthetic */ gm3 F;
    public static final /* synthetic */ gm3 G;
    public static final /* synthetic */ gm3 H;
    public static final /* synthetic */ gm3 I;
    public static final /* synthetic */ gm3 J;
    public static final /* synthetic */ gm3 s;
    public static final /* synthetic */ gm3 w;
    public static final /* synthetic */ gm3 x;
    public static final /* synthetic */ gm3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        pb4 pb4Var = new pb4(a07.class, "MediaHeaderBox.java");
        s = pb4Var.e(pb4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = pb4Var.e(pb4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = pb4Var.e(pb4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = pb4Var.e(pb4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = pb4Var.e(pb4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = pb4Var.e(pb4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        pb4Var.e(pb4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = pb4Var.e(pb4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = pb4Var.e(pb4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = pb4Var.e(pb4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = cwe.b(p4f.h(byteBuffer));
            this.f = cwe.b(p4f.h(byteBuffer));
            this.h = p4f.g(byteBuffer);
            this.n = p4f.h(byteBuffer);
        } else {
            this.e = cwe.b(p4f.g(byteBuffer));
            this.f = cwe.b(p4f.g(byteBuffer));
            this.h = p4f.g(byteBuffer);
            this.n = p4f.g(byteBuffer);
        }
        int f = p4f.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        p4f.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(cwe.a(date));
            byteBuffer.putLong(cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) cwe.a(date));
            byteBuffer.putInt((int) cwe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length != 3) {
            vi6.i(ho4.x("\"", str, "\" language string isn't exactly 3 characters long!"));
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        r4f.d(i, byteBuffer);
        r4f.d(0, byteBuffer);
    }

    @Override // z1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 4;
    }

    public final String toString() {
        yja b = pb4.b(J, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        xr1.s(pb4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        xr1.s(pb4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        xr1.s(pb4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        xr1.s(pb4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        xr1.s(pb4.b(E, this, this));
        return o40.l(sb, this.r, "]");
    }
}
