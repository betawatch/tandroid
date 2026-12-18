// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jk {
    public final kk a;
    public final long b;

    public jk(long j, kk kkVar) {
        this.a = kkVar;
        this.b = j;
    }

    public static jk h(long j, kk kkVar) {
        if (kkVar == null) {
            return null;
        }
        return new jk(j * 1000000000, kkVar);
    }

    public static jk i(String str, kk kkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), kkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static jk j(long j, kk kkVar) {
        if (kkVar == null) {
            return null;
        }
        return new jk(j, kkVar);
    }

    public static jk k(double d, kk kkVar) {
        kk kkVar2 = kk.b;
        if (kkVar == kkVar2) {
            return new jk((long) ((d / ep7.s1(ztc.w0).q4.k.i) * 1.0E9d), kkVar2).o(2);
        }
        kk kkVar3 = kk.a;
        return kkVar == kkVar3 ? new jk((long) (((d * 100000.0d) / ep7.s1(ztc.w0).q4.B3.i) * 1.0E9d), kkVar3).o(0) : h(0L, kkVar);
    }

    public static jk m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, kk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, kk.b);
        }
        return null;
    }

    public static jk n(TL_stars.StarsAmount starsAmount) {
        jk m = m(starsAmount);
        return m != null ? m : j(0L, kk.a);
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
        StringBuilder sb = new StringBuilder(on6.E(a(), ','));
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

    public final jk e(kk kkVar) {
        return this.a == kkVar ? this : k(f(), kkVar);
    }

    public final boolean equals(Object obj) {
        jk jkVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof jk) && (this == (jkVar = (jk) obj) || (this.a == jkVar.a && this.b == jkVar.b));
    }

    public final double f() {
        kk kkVar = this.a;
        if (kkVar == kk.a) {
            return ((c() / 1000.0d) * ep7.s1(ztc.w0).q4.B3.i) / 100.0d;
        }
        if (kkVar == kk.b) {
            return c() * ep7.s1(ztc.w0).q4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        kk kkVar = this.a;
        if (j == 0) {
            int ordinal = kkVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? on6.H(' ', "TonCount", (int) a()) : "" : on6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = kkVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : on6.a0(null, null, 2131743570, b()) : on6.a0(null, null, 2131744637, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final jk o(int i) {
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

    public final jk p() {
        jk o = o(2);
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
        kk kkVar = kk.a;
        long j = this.b;
        kk kkVar2 = this.a;
        if (kkVar2 == kkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (kkVar2 != kk.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
