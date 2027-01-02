// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class oh0 {
    public static final mh0 d;
    public final lh0 a;
    public final Character b;
    public volatile oh0 c;

    static {
        new nh0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new nh0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new oh0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new oh0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new mh0(new lh0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public oh0(lh0 lh0Var, Character ch) {
        boolean z;
        lh0Var.getClass();
        this.a = lh0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = lh0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                d7i.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        d7i.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        d7i.n(i, i + i2, bArr.length);
        lh0 lh0Var = this.a;
        int i3 = lh0Var.f;
        int i4 = lh0Var.d;
        int i5 = 0;
        d7i.f(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(lh0Var.b[((int) (j >>> (i7 - i5))) & lh0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (lh0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        d7i.n(0, i, bArr.length);
        while (i2 < i) {
            lh0 lh0Var = this.a;
            a(i2, Math.min(lh0Var.f, i - i2), sb, bArr);
            i2 += lh0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oh0) {
            oh0 oh0Var = (oh0) obj;
            if (this.a.equals(oh0Var.a) && Objects.equals(this.b, oh0Var.b)) {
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
        lh0 lh0Var = this.a;
        sb.append(lh0Var);
        if (8 % lh0Var.d != 0) {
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

    public oh0(String str, String str2) {
        this(new lh0(str, str2.toCharArray()), (Character) '=');
    }
}
