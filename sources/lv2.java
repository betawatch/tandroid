// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lv2 implements nw3 {
    public final /* synthetic */ byte a;
    public String b;

    public /* synthetic */ lv2(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static lv2 a(z68 z68Var) {
        String str;
        z68Var.O(2);
        int A = z68Var.A();
        int i = A >> 1;
        byte b = 1;
        int A2 = ((A & 1) << 5) | ((z68Var.A() >> 3) & 31);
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
        return new lv2(sb.toString(), b);
    }

    @Override // nw3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // nw3
    public final int k(int i) {
        return -1;
    }

    @Override // nw3
    public final boolean l(int i) {
        return false;
    }

    @Override // nw3
    public final int length() {
        return this.b.length();
    }

    @Override // nw3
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
