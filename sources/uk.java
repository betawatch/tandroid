// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uk {
    public final vk a;
    public final long b;

    public uk(long j, vk vkVar) {
        this.a = vkVar;
        this.b = j;
    }

    public static uk h(long j, vk vkVar) {
        if (vkVar == null) {
            return null;
        }
        return new uk(j * 1000000000, vkVar);
    }

    public static uk i(String str, vk vkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), vkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static uk j(long j, vk vkVar) {
        if (vkVar == null) {
            return null;
        }
        return new uk(j, vkVar);
    }

    public static uk k(double d, vk vkVar) {
        vk vkVar2 = vk.b;
        if (vkVar == vkVar2) {
            return new uk((long) ((d / mk7.w1(t9f.w0).r4.k.i) * 1.0E9d), vkVar2).o(2);
        }
        vk vkVar3 = vk.a;
        return vkVar == vkVar3 ? new uk((long) (((d * 100000.0d) / mk7.w1(t9f.w0).r4.J3.i) * 1.0E9d), vkVar3).o(0) : h(0L, vkVar);
    }

    public static uk m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, vk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, vk.b);
        }
        return null;
    }

    public static uk n(TL_stars.StarsAmount starsAmount) {
        uk m = m(starsAmount);
        return m != null ? m : j(0L, vk.a);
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
        StringBuilder sb = new StringBuilder(fj6.E(a(), ','));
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

    public final uk e(vk vkVar) {
        return this.a == vkVar ? this : k(f(), vkVar);
    }

    public final boolean equals(Object obj) {
        uk ukVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof uk) && (this == (ukVar = (uk) obj) || (this.a == ukVar.a && this.b == ukVar.b));
    }

    public final double f() {
        vk vkVar = this.a;
        if (vkVar == vk.a) {
            return ((c() / 1000.0d) * mk7.w1(t9f.w0).r4.J3.i) / 100.0d;
        }
        if (vkVar == vk.b) {
            return c() * mk7.w1(t9f.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        vk vkVar = this.a;
        if (j == 0) {
            int ordinal = vkVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? fj6.H(' ', "TonCount", (int) a()) : "" : fj6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = vkVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : fj6.a0(null, null, 2131743463, b()) : fj6.a0(null, null, 2131744533, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final uk o(int i) {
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

    public final uk p() {
        uk o = o(2);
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
        vk vkVar = vk.a;
        long j = this.b;
        vk vkVar2 = this.a;
        if (vkVar2 == vkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (vkVar2 != vk.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
