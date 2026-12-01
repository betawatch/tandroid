// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mxd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ mxd(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                gs9 gs9Var = new gs9((byte) 29, z);
                this.c = gs9Var;
                this.d = gs9Var;
                this.b = str;
                break;
            default:
                gs9 gs9Var2 = new gs9((byte) 27, z);
                this.c = gs9Var2;
                this.d = gs9Var2;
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
                gs9 gs9Var = (gs9) ((gs9) this.c).d;
                while (gs9Var != null) {
                    Object obj = gs9Var.c;
                    sb.append(str);
                    String str2 = (String) gs9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    gs9Var = (gs9) gs9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                gs9 gs9Var2 = (gs9) ((gs9) this.c).d;
                while (gs9Var2 != null) {
                    Object obj2 = gs9Var2.c;
                    sb2.append(str);
                    String str3 = (String) gs9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    gs9Var2 = (gs9) gs9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
