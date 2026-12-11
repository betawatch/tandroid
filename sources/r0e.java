// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class r0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r0e(String str, byte b) {
        this.a = b;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 6:
                r0e r0eVar = new r0e(objArr == true ? 1 : 0);
                this.d = r0eVar;
                this.c = r0eVar;
                this.b = str;
                break;
            default:
                op9 op9Var = new op9((byte) 28, z);
                this.c = op9Var;
                this.d = op9Var;
                this.b = str;
                break;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                op9 op9Var = (op9) ((op9) this.c).d;
                while (op9Var != null) {
                    Object obj = op9Var.c;
                    sb.append(str);
                    String str2 = (String) op9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    op9Var = (op9) op9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                r0e r0eVar = (r0e) ((r0e) this.d).d;
                while (r0eVar != null) {
                    Object obj2 = r0eVar.c;
                    sb2.append(str);
                    String str3 = (String) r0eVar.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    r0eVar = (r0e) r0eVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ r0e(byte b) {
        this.a = b;
    }
}
