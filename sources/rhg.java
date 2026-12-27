// default package

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class rhg {
    public static final ahg d;
    public final ugg a;
    public final Character b;
    public volatile rhg c;

    static {
        new ghg("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ghg("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new rhg("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new rhg("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new ahg(new ugg("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public rhg(ugg uggVar, Character ch) {
        this.a = uggVar;
        if (ch != null) {
            byte[] bArr = uggVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                no6.j(tbh.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        sbh.b(0, i, bArr.length);
        while (i2 < i) {
            ugg uggVar = this.a;
            b(i2, Math.min(uggVar.f, i - i2), sb, bArr);
            i2 += uggVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        sbh.b(i, i + i2, bArr.length);
        ugg uggVar = this.a;
        int i3 = uggVar.f;
        int i4 = uggVar.d;
        if (i2 > i3) {
            le8.d();
            return;
        }
        int i5 = 0;
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = (i2 + 1) << 3;
        while (i5 < (i2 << 3)) {
            sb.append(uggVar.b[((int) (j >>> ((i7 - i4) - i5))) & uggVar.c]);
            i5 += i4;
        }
        if (this.b != null) {
            while (i5 < (uggVar.f << 3)) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    public final String c(int i, byte[] bArr) {
        sbh.b(0, i, bArr.length);
        ugg uggVar = this.a;
        int i2 = uggVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(uggVar.e * jeh.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            ns7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rhg) {
            rhg rhgVar = (rhg) obj;
            if (this.a.equals(rhgVar.a) && Objects.equals(this.b, rhgVar.b)) {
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
        ugg uggVar = this.a;
        sb.append(uggVar);
        if (8 % uggVar.d != 0) {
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

    public rhg(String str, String str2) {
        this(new ugg(str, str2.toCharArray()), (Character) '=');
    }
}
