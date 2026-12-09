// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ik {
    public final jk a;
    public final long b;

    public ik(long j, jk jkVar) {
        this.a = jkVar;
        this.b = j;
    }

    public static ik h(long j, jk jkVar) {
        if (jkVar == null) {
            return null;
        }
        return new ik(j * 1000000000, jkVar);
    }

    public static ik i(String str, jk jkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), jkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static ik j(long j, jk jkVar) {
        if (jkVar == null) {
            return null;
        }
        return new ik(j, jkVar);
    }

    public static ik k(double d, jk jkVar) {
        jk jkVar2 = jk.b;
        if (jkVar == jkVar2) {
            return new ik((long) ((d / xi7.s1(njc.t0).n4.k.i) * 1.0E9d), jkVar2).o(2);
        }
        jk jkVar3 = jk.a;
        return jkVar == jkVar3 ? new ik((long) (((d * 100000.0d) / xi7.s1(njc.t0).n4.C3.i) * 1.0E9d), jkVar3).o(0) : h(0L, jkVar);
    }

    public static ik m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, jk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, jk.b);
        }
        return null;
    }

    public static ik n(TL_stars.StarsAmount starsAmount) {
        ik m = m(starsAmount);
        return m != null ? m : j(0L, jk.a);
    }

    public final long a() {
        return this.b / 1000000000;
    }

    public final String b() {
        BigDecimal divide = new BigDecimal(this.b).divide(BigDecimal.valueOf(1000000000L), MathContext.UNLIMITED);
        return (divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros()).toPlainString();
    }

    public final double c() {
        return this.b / 1.0E9d;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder(kh6.E(a(), ','));
        long j = this.b % 1000000000;
        if (j == 0) {
            return sb.toString();
        }
        sb.append('.');
        String l = Long.toString(j);
        int length = 9 - l.length();
        for (int i = 0; i < length; i++) {
            sb.append('0');
        }
        int length2 = l.length();
        while (length2 > 0 && l.charAt(length2 - 1) == '0') {
            length2--;
        }
        sb.append((CharSequence) l, 0, length2);
        return sb.toString();
    }

    public final ik e(jk jkVar) {
        return this.a == jkVar ? this : k(f(), jkVar);
    }

    public final boolean equals(Object obj) {
        ik ikVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof ik) && (this == (ikVar = (ik) obj) || (this.a == ikVar.a && this.b == ikVar.b));
    }

    public final double f() {
        jk jkVar = this.a;
        if (jkVar == jk.a) {
            return ((c() / 1000.0d) * xi7.s1(njc.t0).n4.C3.i) / 100.0d;
        }
        if (jkVar == jk.b) {
            return c() * xi7.s1(njc.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        jk jkVar = this.a;
        if (j == 0) {
            int ordinal = jkVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? kh6.H(' ', "TonCount", (int) a()) : "" : kh6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = jkVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : kh6.a0(null, null, 2131743636, b()) : kh6.a0(null, null, 2131744703, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final ik o(int i) {
        long j = 9 - i;
        if (j <= 0) {
            return this;
        }
        long j2 = 1;
        for (int i2 = 0; i2 < j; i2++) {
            j2 *= 10;
        }
        return j((this.b / j2) * j2, this.a);
    }

    public final ik p() {
        ik o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final TL_stars.StarsAmount q() {
        jk jkVar = jk.a;
        long j = this.b;
        jk jkVar2 = this.a;
        if (jkVar2 == jkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (jkVar2 != jk.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
