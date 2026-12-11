// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qv2 {
    public final /* synthetic */ byte a;
    public String b;

    public /* synthetic */ qv2(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static qv2 a(o58 o58Var) {
        String str;
        o58Var.O(2);
        int A = o58Var.A();
        int i = A >> 1;
        byte b = 1;
        int A2 = ((A & 1) << 5) | ((o58Var.A() >> 3) & 31);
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
        return new qv2(sb.toString(), b);
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
