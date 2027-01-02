// default package

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class pkh {
    public static final yjh d;
    public final sjh a;
    public final Character b;
    public volatile pkh c;

    static {
        new ekh("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ekh("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new pkh("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new pkh("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new yjh(new sjh("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public pkh(sjh sjhVar, Character ch) {
        this.a = sjhVar;
        if (ch != null) {
            byte[] bArr = sjhVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ld6.l(lji.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        kji.b(0, i, bArr.length);
        while (i2 < i) {
            sjh sjhVar = this.a;
            b(i2, Math.min(sjhVar.f, i - i2), sb, bArr);
            i2 += sjhVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        kji.b(i, i + i2, bArr.length);
        sjh sjhVar = this.a;
        int i3 = sjhVar.f;
        int i4 = sjhVar.d;
        if (i2 > i3) {
            r28.d();
            return;
        }
        int i5 = 0;
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = (i2 + 1) << 3;
        while (i5 < (i2 << 3)) {
            sb.append(sjhVar.b[((int) (j >>> ((i7 - i4) - i5))) & sjhVar.c]);
            i5 += i4;
        }
        if (this.b != null) {
            while (i5 < (sjhVar.f << 3)) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    public final String c(int i, byte[] bArr) {
        kji.b(0, i, bArr.length);
        sjh sjhVar = this.a;
        int i2 = sjhVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(sjhVar.e * uli.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            ig7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pkh) {
            pkh pkhVar = (pkh) obj;
            if (this.a.equals(pkhVar.a) && Objects.equals(this.b, pkhVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sjh sjhVar = this.a;
        sb.append(sjhVar);
        if (8 % sjhVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public pkh(String str, String str2) {
        this(new sjh(str, str2.toCharArray()), (Character) '=');
    }
}
