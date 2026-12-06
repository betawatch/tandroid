// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ g0e(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                ou9 ou9Var = new ou9((byte) 29, z);
                this.c = ou9Var;
                this.d = ou9Var;
                this.b = str;
                break;
            default:
                ou9 ou9Var2 = new ou9((byte) 27, z);
                this.c = ou9Var2;
                this.d = ou9Var2;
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
                ou9 ou9Var = (ou9) ((ou9) this.c).d;
                while (ou9Var != null) {
                    Object obj = ou9Var.c;
                    sb.append(str);
                    String str2 = (String) ou9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    ou9Var = (ou9) ou9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                ou9 ou9Var2 = (ou9) ((ou9) this.c).d;
                while (ou9Var2 != null) {
                    Object obj2 = ou9Var2.c;
                    sb2.append(str);
                    String str3 = (String) ou9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    ou9Var2 = (ou9) ou9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
