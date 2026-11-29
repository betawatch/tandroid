// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ru2 {
    public String a;

    public static ru2 a(n08 n08Var) {
        String str;
        n08Var.O(2);
        int A = n08Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((n08Var.A() >> 3) & 31);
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
        String sb2 = sb.toString();
        ru2 ru2Var = new ru2();
        ru2Var.a = sb2;
        return ru2Var;
    }
}
