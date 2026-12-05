// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iv2 {
    public String a;

    public static iv2 a(l48 l48Var) {
        String str;
        l48Var.O(2);
        int A = l48Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((l48Var.A() >> 3) & 31);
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
        iv2 iv2Var = new iv2();
        iv2Var.a = sb2;
        return iv2Var;
    }
}
