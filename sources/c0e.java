// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ c0e(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                du9 du9Var = new du9((byte) 29, z);
                this.c = du9Var;
                this.d = du9Var;
                this.b = str;
                break;
            default:
                du9 du9Var2 = new du9((byte) 27, z);
                this.c = du9Var2;
                this.d = du9Var2;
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
                du9 du9Var = (du9) ((du9) this.c).d;
                while (du9Var != null) {
                    Object obj = du9Var.c;
                    sb.append(str);
                    String str2 = (String) du9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    du9Var = (du9) du9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                du9 du9Var2 = (du9) ((du9) this.c).d;
                while (du9Var2 != null) {
                    Object obj2 = du9Var2.c;
                    sb2.append(str);
                    String str3 = (String) du9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    du9Var2 = (du9) du9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
