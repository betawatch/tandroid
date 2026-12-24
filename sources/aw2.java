// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class aw2 {
    public String a;

    public static aw2 a(m88 m88Var) {
        String str;
        m88Var.O(2);
        int A = m88Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((m88Var.A() >> 3) & 31);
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
        aw2 aw2Var = new aw2();
        aw2Var.a = sb2;
        return aw2Var;
    }
}
