// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nyd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ nyd(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                ys9 ys9Var = new ys9((byte) 29, z);
                this.c = ys9Var;
                this.d = ys9Var;
                this.b = str;
                break;
            default:
                ys9 ys9Var2 = new ys9((byte) 27, z);
                this.c = ys9Var2;
                this.d = ys9Var2;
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
                ys9 ys9Var = (ys9) ((ys9) this.c).d;
                while (ys9Var != null) {
                    Object obj = ys9Var.c;
                    sb.append(str);
                    String str2 = (String) ys9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    ys9Var = (ys9) ys9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                ys9 ys9Var2 = (ys9) ((ys9) this.c).d;
                while (ys9Var2 != null) {
                    Object obj2 = ys9Var2.c;
                    sb2.append(str);
                    String str3 = (String) ys9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    ys9Var2 = (ys9) ys9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
