// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jwd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ jwd(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                er9 er9Var = new er9((byte) 29, z);
                this.c = er9Var;
                this.d = er9Var;
                this.b = str;
                break;
            default:
                er9 er9Var2 = new er9((byte) 27, z);
                this.c = er9Var2;
                this.d = er9Var2;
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
                er9 er9Var = (er9) ((er9) this.c).d;
                while (er9Var != null) {
                    Object obj = er9Var.c;
                    sb.append(str);
                    String str2 = (String) er9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    er9Var = (er9) er9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                er9 er9Var2 = (er9) ((er9) this.c).d;
                while (er9Var2 != null) {
                    Object obj2 = er9Var2.c;
                    sb2.append(str);
                    String str3 = (String) er9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    er9Var2 = (er9) er9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
