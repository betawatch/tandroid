// default package

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class j6d implements fa4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final ryb b;
    public final lpf d;
    public final boolean e;
    public ha4 f;
    public int h;
    public final d38 c = new d38();
    public byte[] g = new byte[1024];

    public j6d(String str, ryb rybVar, lpf lpfVar, boolean z) {
        this.a = str;
        this.b = rybVar;
        this.d = lpfVar;
        this.e = z;
    }

    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        String n;
        this.f.getClass();
        int i2 = (int) ((cd3) ga4Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            bArr = Arrays.copyOf(bArr, ((i2 != -1 ? i2 : bArr.length) * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((cd3) ga4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        d38 d38Var = new d38(this.g);
        k6d.d(d38Var);
        String n2 = d38Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n2)) {
                while (true) {
                    String n3 = d38Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    }
                    if (k6d.a.matcher(n3).matches()) {
                        do {
                            n = d38Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = i6d.a.matcher(n3);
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
                long c = k6d.c(group);
                String str = hic.a;
                long b = this.b.b(hic.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                v7c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                d38 d38Var2 = this.c;
                d38Var2.L(i6, bArr2);
                g.e(this.h, d38Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
            if (n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(n2);
                if (!matcher3.find()) {
                    throw g38.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                }
                Matcher matcher4 = j.matcher(n2);
                if (!matcher4.find()) {
                    throw g38.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j3 = k6d.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = hic.a;
                j2 = hic.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n2 = d38Var.n(StandardCharsets.UTF_8);
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        cd3 cd3Var = (cd3) ga4Var;
        cd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        d38 d38Var = this.c;
        d38Var.L(6, bArr);
        if (k6d.a(d38Var)) {
            return true;
        }
        cd3Var.d(this.g, 6, 3, false);
        d38Var.L(9, this.g);
        return k6d.a(d38Var);
    }

    @Override // fa4
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        if (this.e) {
            ha4Var = new qk4(ha4Var, this.d);
        }
        this.f = ha4Var;
        ha4Var.m0(new od0(-9223372036854775807L));
    }

    public final v7c g(long j2) {
        v7c e0 = this.f.e0(0, 3);
        dr4 dr4Var = new dr4();
        dr4Var.s = jk7.n("text/vtt");
        dr4Var.d = this.a;
        dr4Var.x = j2;
        zzb.v(dr4Var, e0);
        this.f.B();
        return e0;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
