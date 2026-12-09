// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sv2 {
    public final /* synthetic */ byte a;
    public String b;

    public /* synthetic */ sv2(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public static sv2 a(z58 z58Var) {
        String str;
        z58Var.O(2);
        int A = z58Var.A();
        int i = A >> 1;
        byte b = 1;
        int A2 = ((A & 1) << 5) | ((z58Var.A() >> 3) & 31);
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
        return new sv2(sb.toString(), b);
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
