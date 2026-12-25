// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hw3 implements sz3 {
    public final /* synthetic */ byte a = 1;
    public String b;

    public hw3(String str) {
        this.b = str;
    }

    public static hw3 c(yd8 yd8Var) {
        String str;
        yd8Var.O(2);
        int A = yd8Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((yd8Var.A() >> 3) & 31);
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
        return new hw3(sb.toString());
    }

    @Override // sz3
    public final int a(int i) {
        return -1;
    }

    @Override // sz3
    public final boolean b(int i) {
        return false;
    }

    @Override // sz3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // sz3
    public final int length() {
        return this.b.length();
    }

    @Override // sz3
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

    public /* synthetic */ hw3() {
    }
}
