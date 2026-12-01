// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pu2 {
    public String a;

    public /* synthetic */ pu2(String str) {
        this.a = str;
    }

    public static pu2 a(n28 n28Var) {
        String str;
        n28Var.O(2);
        int A = n28Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((n28Var.A() >> 3) & 31);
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
