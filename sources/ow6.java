// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ow6 extends h2 {
    public static final /* synthetic */ gj4 E;
    public static final /* synthetic */ gj4 F;
    public static final /* synthetic */ gj4 G;
    public static final /* synthetic */ gj4 H;
    public static final /* synthetic */ gj4 I;
    public static final /* synthetic */ gj4 J;
    public static final /* synthetic */ gj4 s;
    public static final /* synthetic */ gj4 w;
    public static final /* synthetic */ gj4 x;
    public static final /* synthetic */ gj4 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        va4 va4Var = new va4(ow6.class, "MediaHeaderBox.java");
        s = va4Var.e(va4Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = va4Var.e(va4Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        J = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = va4Var.e(va4Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = va4Var.e(va4Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        E = va4Var.e(va4Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        F = va4Var.e(va4Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        va4Var.e(va4Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        G = va4Var.e(va4Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        H = va4Var.e(va4Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        I = va4Var.e(va4Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = poe.b(uwe.h(byteBuffer));
            this.f = poe.b(uwe.h(byteBuffer));
            this.h = uwe.g(byteBuffer);
            this.n = uwe.h(byteBuffer);
        } else {
            this.e = poe.b(uwe.g(byteBuffer));
            this.f = poe.b(uwe.g(byteBuffer));
            this.h = uwe.g(byteBuffer);
            this.n = uwe.g(byteBuffer);
        }
        int f = uwe.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        uwe.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(poe.a(date));
            byteBuffer.putLong(poe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) poe.a(date));
            byteBuffer.putInt((int) poe.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length != 3) {
            pf6.i(en4.x("\"", str, "\" language string isn't exactly 3 characters long!"));
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        wwe.d(i, byteBuffer);
        wwe.d(0, byteBuffer);
    }

    @Override // z1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 4;
    }

    public final String toString() {
        d5d b = va4.b(J, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        dq1.r(va4.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        dq1.r(va4.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        dq1.r(va4.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        dq1.r(va4.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        dq1.r(va4.b(E, this, this));
        return a10.k(sb, this.r, "]");
    }
}
