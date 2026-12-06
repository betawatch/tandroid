// default package

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f8d implements ia4 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final o0c b;
    public final grf d;
    public final boolean e;
    public ka4 f;
    public int h;
    public final r48 c = new r48();
    public byte[] g = new byte[1024];

    public f8d(String str, o0c o0cVar, grf grfVar, boolean z) {
        this.a = str;
        this.b = o0cVar;
        this.d = grfVar;
        this.e = z;
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        String n;
        this.f.getClass();
        int i2 = (int) ((hd3) ja4Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            bArr = Arrays.copyOf(bArr, ((i2 != -1 ? i2 : bArr.length) * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((hd3) ja4Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        r48 r48Var = new r48(this.g);
        g8d.d(r48Var);
        String n2 = r48Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n2)) {
                while (true) {
                    String n3 = r48Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    }
                    if (g8d.a.matcher(n3).matches()) {
                        do {
                            n = r48Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = e8d.a.matcher(n3);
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
                long c = g8d.c(group);
                String str = dkc.a;
                long b = this.b.b(dkc.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                p9c g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                r48 r48Var2 = this.c;
                r48Var2.L(i6, bArr2);
                g.e(this.h, r48Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
            if (n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(n2);
                if (!matcher3.find()) {
                    throw u48.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                }
                Matcher matcher4 = j.matcher(n2);
                if (!matcher4.find()) {
                    throw u48.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j3 = g8d.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = dkc.a;
                j2 = dkc.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n2 = r48Var.n(StandardCharsets.UTF_8);
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(this.g, 0, 6, false);
        byte[] bArr = this.g;
        r48 r48Var = this.c;
        r48Var.L(6, bArr);
        if (g8d.a(r48Var)) {
            return true;
        }
        hd3Var.d(this.g, 6, 3, false);
        r48Var.L(9, this.g);
        return g8d.a(r48Var);
    }

    @Override // ia4
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        if (this.e) {
            ka4Var = new dl4(ka4Var, this.d);
        }
        this.f = ka4Var;
        ka4Var.l0(new td0(-9223372036854775807L));
    }

    public final p9c g(long j2) {
        p9c a0 = this.f.a0(0, 3);
        nr4 nr4Var = new nr4();
        nr4Var.s = al7.n("text/vtt");
        nr4Var.d = this.a;
        nr4Var.x = j2;
        pvb.v(nr4Var, a0);
        this.f.B();
        return a0;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
