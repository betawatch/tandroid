// default package

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r8g implements e84 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final c0f b;
    public final cri d;
    public final boolean e;
    public g84 f;
    public int h;
    public final r18 c = new r18();
    public byte[] g = new byte[1024];

    public r8g(String str, c0f c0fVar, cri criVar, boolean z) {
        this.a = str;
        this.b = c0fVar;
        this.d = criVar;
        this.e = z;
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        String n;
        this.f.getClass();
        int i2 = (int) ((ab3) f84Var).c;
        int i3 = this.h;
        byte[] bArr = this.g;
        if (i3 == bArr.length) {
            bArr = Arrays.copyOf(bArr, ((i2 != -1 ? i2 : bArr.length) * 3) / 2);
            this.g = bArr;
        }
        int i4 = this.h;
        int read = ((ab3) f84Var).read(bArr, i4, bArr.length - i4);
        if (read != -1) {
            int i5 = this.h + read;
            this.h = i5;
            if (i2 == -1 || i5 != i2) {
                return 0;
            }
        }
        r18 r18Var = new r18(this.g);
        s8g.d(r18Var);
        String n2 = r18Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n2)) {
                while (true) {
                    String n3 = r18Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    }
                    if (s8g.a.matcher(n3).matches()) {
                        do {
                            n = r18Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = q8g.a.matcher(n3);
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
                long c = s8g.c(group);
                String str = ojf.a;
                long b = this.b.b(ojf.g0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                p8f g = g(b - c);
                byte[] bArr2 = this.g;
                int i6 = this.h;
                r18 r18Var2 = this.c;
                r18Var2.L(i6, bArr2);
                g.e(this.h, r18Var2);
                g.a(b, 1, this.h, 0, null);
                return -1;
            }
            if (n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(n2);
                if (!matcher3.find()) {
                    throw u18.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                }
                Matcher matcher4 = j.matcher(n2);
                if (!matcher4.find()) {
                    throw u18.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j3 = s8g.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = ojf.a;
                j2 = ojf.g0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n2 = r18Var.n(StandardCharsets.UTF_8);
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        ab3 ab3Var = (ab3) f84Var;
        ab3Var.j(this.g, 0, 6, false);
        byte[] bArr = this.g;
        r18 r18Var = this.c;
        r18Var.L(6, bArr);
        if (s8g.a(r18Var)) {
            return true;
        }
        ab3Var.j(this.g, 6, 3, false);
        r18Var.L(9, this.g);
        return s8g.a(r18Var);
    }

    @Override // e84
    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        if (this.e) {
            g84Var = new mi4(g84Var, this.d);
        }
        this.f = g84Var;
        g84Var.I1(new je0(-9223372036854775807L));
    }

    public final p8f g(long j2) {
        p8f D1 = this.f.D1(0, 3);
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("text/vtt");
        vo4Var.d = this.a;
        vo4Var.x = j2;
        dja.s(vo4Var, D1);
        this.f.J0();
        return D1;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
