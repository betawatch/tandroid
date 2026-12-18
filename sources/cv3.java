// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cv3 implements my3 {
    public final /* synthetic */ byte a;
    public String b;

    public /* synthetic */ cv3(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static cv3 c(jd8 jd8Var) {
        String str;
        jd8Var.O(2);
        int A = jd8Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((jd8Var.A() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(A2 < 10 ? ".0" : ".");
        sb.append(A2);
        return new cv3(sb.toString(), (byte) 0);
    }

    @Override // my3
    public final int a(int i) {
        return -1;
    }

    @Override // my3
    public final boolean b(int i) {
        return false;
    }

    @Override // my3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // my3
    public final int length() {
        return this.b.length();
    }

    @Override // my3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            case 2:
            default:
                return super.toString();
            case 3:
                return "<" + this.b + '>';
        }
    }
}
