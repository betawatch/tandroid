// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cw2 {
    public String a;

    public static cw2 a(v68 v68Var) {
        String str;
        v68Var.O(2);
        int A = v68Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((v68Var.A() >> 3) & 31);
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
        cw2 cw2Var = new cw2();
        cw2Var.a = sb2;
        return cw2Var;
    }
}
