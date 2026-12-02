// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nxd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ nxd(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                is9 is9Var = new is9((byte) 29, z);
                this.c = is9Var;
                this.d = is9Var;
                this.b = str;
                break;
            default:
                is9 is9Var2 = new is9((byte) 27, z);
                this.c = is9Var2;
                this.d = is9Var2;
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
                is9 is9Var = (is9) ((is9) this.c).d;
                while (is9Var != null) {
                    Object obj = is9Var.c;
                    sb.append(str);
                    String str2 = (String) is9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    is9Var = (is9) is9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                is9 is9Var2 = (is9) ((is9) this.c).d;
                while (is9Var2 != null) {
                    Object obj2 = is9Var2.c;
                    sb2.append(str);
                    String str3 = (String) is9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    is9Var2 = (is9) is9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
