// default package

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l5f implements lf4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final lvd b;
    public final nch d;
    public final boolean e;
    public nf4 f;
    public int h;
    public final td8 c = new td8();
    public byte[] g = new byte[1024];

    public l5f(String str, lvd lvdVar, nch nchVar, boolean z) {
        this.a = str;
        this.b = lvdVar;
        this.d = nchVar;
        this.e = z;
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        String n;
        this.f.getClass();
        int i2 = (int) ((og3) mf4Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            bArr = Arrays.copyOf(bArr, ((i2 != -1 ? i2 : bArr.length) * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((og3) mf4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        td8 td8Var = new td8(this.g);
        m5f.d(td8Var);
        String n2 = td8Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n2)) {
                while (true) {
                    String n3 = td8Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    }
                    if (m5f.a.matcher(n3).matches()) {
                        do {
                            n = td8Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = k5f.a.matcher(n3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    g(0L);
                    return -1;
                }
                String group = matcher.group(1);
                group.getClass();
                long c = m5f.c(group);
                String str = ufe.a;
                long b = this.b.b(ufe.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                m4e g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                td8 td8Var2 = this.c;
                td8Var2.L(i6, bArr2);
                g.e(this.h, td8Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
            if (n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(n2);
                if (!matcher3.find()) {
                    throw wd8.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                }
                Matcher matcher4 = j.matcher(n2);
                if (!matcher4.find()) {
                    throw wd8.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j3 = m5f.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = ufe.a;
                j2 = ufe.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n2 = td8Var.n(StandardCharsets.UTF_8);
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        og3 og3Var = (og3) mf4Var;
        og3Var.e(this.g, 0, 6, false);
        byte[] bArr = this.g;
        td8 td8Var = this.c;
        td8Var.L(6, bArr);
        if (m5f.a(td8Var)) {
            return true;
        }
        og3Var.e(this.g, 6, 3, false);
        td8Var.L(9, this.g);
        return m5f.a(td8Var);
    }

    @Override // lf4
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        if (this.e) {
            nf4Var = new lq4(nf4Var, this.d);
        }
        this.f = nf4Var;
        nf4Var.E0(new if0(-9223372036854775807L));
    }

    public final m4e g(long j2) {
        m4e D0 = this.f.D0(0, 3);
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("text/vtt");
        ax4Var.d = this.a;
        ax4Var.x = j2;
        uwb.t(ax4Var, D0);
        this.f.S();
        return D0;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
