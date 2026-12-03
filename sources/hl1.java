// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class hl1 implements vo8 {
    public static hl1 a(String str) {
        int length = str.length();
        if (length != 0) {
            return length != 1 ? length != 2 ? new cl1(str) : new fl1(str.charAt(0), str.charAt(1)) : new el1(str.charAt(0), (byte) 0);
        }
        return bl1.f;
    }

    public static String d(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Override // vo8
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c);

    public hl1 c() {
        return new cl1(this);
    }
}
