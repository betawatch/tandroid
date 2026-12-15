// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cw2 {
    public String a;

    public static cw2 a(s68 s68Var) {
        String str;
        s68Var.O(2);
        int A = s68Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((s68Var.A() >> 3) & 31);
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
