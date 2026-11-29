// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dvd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ dvd(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                gq9 gq9Var = new gq9((byte) 29, z);
                this.c = gq9Var;
                this.d = gq9Var;
                this.b = str;
                break;
            default:
                gq9 gq9Var2 = new gq9((byte) 27, z);
                this.c = gq9Var2;
                this.d = gq9Var2;
                this.b = str;
                break;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                gq9 gq9Var = (gq9) ((gq9) this.c).d;
                while (gq9Var != null) {
                    Object obj = gq9Var.c;
                    sb.append(str);
                    String str2 = (String) gq9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    gq9Var = (gq9) gq9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                gq9 gq9Var2 = (gq9) ((gq9) this.c).d;
                while (gq9Var2 != null) {
                    Object obj2 = gq9Var2.c;
                    sb2.append(str);
                    String str3 = (String) gq9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    gq9Var2 = (gq9) gq9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
