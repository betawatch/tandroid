// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pu2 {
    public String a;

    public /* synthetic */ pu2(String str) {
        this.a = str;
    }

    public static pu2 a(m28 m28Var) {
        String str;
        m28Var.O(2);
        int A = m28Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((m28Var.A() >> 3) & 31);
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
        return new pu2(sb.toString());
    }
}
