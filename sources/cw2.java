// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cw2 {
    public String a;

    public static cw2 a(p68 p68Var) {
        String str;
        p68Var.O(2);
        int A = p68Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((p68Var.A() >> 3) & 31);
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
