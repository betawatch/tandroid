// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class au6 extends g2 {
    public static final /* synthetic */ ya3 H;
    public static final /* synthetic */ ya3 I;
    public static final /* synthetic */ ya3 J;
    public static final /* synthetic */ ya3 K;
    public static final /* synthetic */ ya3 L;
    public static final /* synthetic */ ya3 M;
    public static final /* synthetic */ ya3 s;
    public static final /* synthetic */ ya3 w;
    public static final /* synthetic */ ya3 x;
    public static final /* synthetic */ ya3 y;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public String r;

    static {
        u84 u84Var = new u84(au6.class, "MediaHeaderBox.java");
        s = u84Var.e(u84Var.d("getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        w = u84Var.e(u84Var.d("getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.util.Date"));
        M = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        x = u84Var.e(u84Var.d("getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        y = u84Var.e(u84Var.d("getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "long"));
        H = u84Var.e(u84Var.d("getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "java.lang.String"));
        I = u84Var.e(u84Var.d("setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "void"));
        u84Var.e(u84Var.d("setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "void"));
        J = u84Var.e(u84Var.d("setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "timescale", "void"));
        K = u84Var.e(u84Var.d("setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "long", "duration", "void"));
        L = u84Var.e(u84Var.d("setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", "language", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qsh.b(l1i.h(byteBuffer));
            this.f = qsh.b(l1i.h(byteBuffer));
            this.h = l1i.g(byteBuffer);
            this.n = l1i.h(byteBuffer);
        } else {
            this.e = qsh.b(l1i.g(byteBuffer));
            this.f = qsh.b(l1i.g(byteBuffer));
            this.h = l1i.g(byteBuffer);
            this.n = l1i.g(byteBuffer);
        }
        int f = l1i.f(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((f >> ((2 - i) * 5)) & 31) + 96));
        }
        this.r = sb.toString();
        l1i.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qsh.a(date));
            byteBuffer.putLong(qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qsh.a(date));
            byteBuffer.putInt((int) qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        String str = this.r;
        if (str.getBytes().length != 3) {
            ld6.l(tm6.p("\"", str, "\" language string isn't exactly 3 characters long!"));
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        o1i.d(i, byteBuffer);
        o1i.d(0, byteBuffer);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 4;
    }

    public final String toString() {
        m7g b = u84.b(M, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("MediaHeaderBox[creationTime=");
        op1.q(u84.b(s, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        op1.q(u84.b(w, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        op1.q(u84.b(x, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        op1.q(u84.b(y, this, this));
        sb.append(this.n);
        sb.append(";language=");
        op1.q(u84.b(H, this, this));
        return b50.k(sb, this.r, "]");
    }
}
