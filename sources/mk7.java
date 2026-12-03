// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mk7 {
    public final vk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ oo3 e;

    public mk7(oo3 oo3Var, vk7 vk7Var, int i, int i2, int i3) {
        this.e = oo3Var;
        this.a = vk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        vk7 vk7Var = this.a;
        vk7 vk7Var2 = vk7.h;
        int i = this.d;
        if (vk7Var != vk7Var2) {
            return i;
        }
        qk4 qk4Var = (qk4) this.e.c;
        av3 av3Var = (av3) qk4Var.c;
        String str = (String) qk4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(av3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        vk7 vk7Var = this.a;
        sb.append(vk7Var);
        sb.append('(');
        qk4 qk4Var = (qk4) this.e.c;
        if (vk7Var == vk7.n) {
            av3 av3Var = (av3) qk4Var.c;
            sb.append(av3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) qk4Var.b;
            int i = this.d;
            int i2 = this.b;
            String substring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) < ' ' || substring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(substring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
