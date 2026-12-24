// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jw3 implements uz3 {
    public final /* synthetic */ byte a = 1;
    public String b;

    public jw3(String str) {
        this.b = str;
    }

    public static jw3 c(ye8 ye8Var) {
        String str;
        ye8Var.O(2);
        int A = ye8Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((ye8Var.A() >> 3) & 31);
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
        return new jw3(sb.toString());
    }

    @Override // uz3
    public final int a(int i) {
        return -1;
    }

    @Override // uz3
    public final boolean b(int i) {
        return false;
    }

    @Override // uz3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // uz3
    public final int length() {
        return this.b.length();
    }

    @Override // uz3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jw3() {
    }
}
