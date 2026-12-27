// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hl {
    public final il a;
    public final long b;

    public hl(long j, il ilVar) {
        this.a = ilVar;
        this.b = j;
    }

    public static hl h(long j, il ilVar) {
        if (ilVar == null) {
            return null;
        }
        return new hl(j * 1000000000, ilVar);
    }

    public static hl i(String str, il ilVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), ilVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static hl j(long j, il ilVar) {
        if (ilVar == null) {
            return null;
        }
        return new hl(j, ilVar);
    }

    public static hl k(double d, il ilVar) {
        il ilVar2 = il.b;
        if (ilVar == ilVar2) {
            return new hl((long) ((d / wp7.w1(aee.w0).r4.k.i) * 1.0E9d), ilVar2).o(2);
        }
        il ilVar3 = il.a;
        return ilVar == ilVar3 ? new hl((long) (((d * 100000.0d) / wp7.w1(aee.w0).r4.H3.i) * 1.0E9d), ilVar3).o(0) : h(0L, ilVar);
    }

    public static hl m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, il.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, il.b);
        }
        return null;
    }

    public static hl n(TL_stars.StarsAmount starsAmount) {
        hl m = m(starsAmount);
        return m != null ? m : j(0L, il.a);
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
        StringBuilder sb = new StringBuilder(oo6.E(a(), ','));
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

    public final hl e(il ilVar) {
        return this.a == ilVar ? this : k(f(), ilVar);
    }

    public final boolean equals(Object obj) {
        hl hlVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof hl) && (this == (hlVar = (hl) obj) || (this.a == hlVar.a && this.b == hlVar.b));
    }

    public final double f() {
        il ilVar = this.a;
        if (ilVar == il.a) {
            return ((c() / 1000.0d) * wp7.w1(aee.w0).r4.H3.i) / 100.0d;
        }
        if (ilVar == il.b) {
            return c() * wp7.w1(aee.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        il ilVar = this.a;
        if (j == 0) {
            int ordinal = ilVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? oo6.H(' ', "TonCount", (int) a()) : "" : oo6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = ilVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : oo6.a0(null, null, 2131743497, b()) : oo6.a0(null, null, 2131744566, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final hl o(int i) {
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

    public final hl p() {
        hl o = o(2);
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
        il ilVar = il.a;
        long j = this.b;
        il ilVar2 = this.a;
        if (ilVar2 == ilVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (ilVar2 != il.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
