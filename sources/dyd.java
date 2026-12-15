// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class dyd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ dyd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                dyd dydVar = new dyd((byte) 1);
                this.c = dydVar;
                this.d = dydVar;
                this.b = str;
                break;
            default:
                en9 en9Var = new en9((byte) 29);
                this.c = en9Var;
                this.d = en9Var;
                this.b = str;
                break;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                en9 en9Var = (en9) ((en9) this.c).d;
                while (en9Var != null) {
                    Object obj = en9Var.c;
                    sb.append(str);
                    String str2 = (String) en9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    en9Var = (en9) en9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                dyd dydVar = (dyd) ((dyd) this.c).d;
                while (dydVar != null) {
                    Object obj2 = dydVar.c;
                    sb2.append(str);
                    String str3 = (String) dydVar.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    dydVar = (dyd) dydVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public dyd() {
        this.a = (byte) 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public /* synthetic */ dyd(byte b) {
        this.a = b;
    }
}
