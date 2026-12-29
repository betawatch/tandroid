// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mv2 implements ow3 {
    public final /* synthetic */ byte a;
    public String b;

    public /* synthetic */ mv2(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static mv2 a(r88 r88Var) {
        String str;
        r88Var.O(2);
        int A = r88Var.A();
        int i = A >> 1;
        byte b = 1;
        int A2 = ((A & 1) << 5) | ((r88Var.A() >> 3) & 31);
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
        return new mv2(sb.toString(), b);
    }

    @Override // ow3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // ow3
    public final int k(int i) {
        return -1;
    }

    @Override // ow3
    public final boolean l(int i) {
        return false;
    }

    @Override // ow3
    public final int length() {
        return this.b.length();
    }

    @Override // ow3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return this.b;
            case 3:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
