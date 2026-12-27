// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class nof {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public nof(String str, byte b) {
        this.a = b;
        switch (b) {
            case 6:
                nof nofVar = new nof((byte) 3);
                this.c = nofVar;
                this.d = nofVar;
                this.b = str;
                break;
            case 11:
                nof nofVar2 = new nof((byte) 5);
                this.c = nofVar2;
                this.d = nofVar2;
                this.b = str;
                break;
            default:
                nof nofVar3 = new nof((byte) 1);
                this.c = nofVar3;
                this.d = nofVar3;
                this.b = str;
                break;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void b(Object obj, String str) {
        nof nofVar = new nof((byte) 1);
        ((nof) this.d).d = nofVar;
        this.d = nofVar;
        nofVar.c = obj;
        nofVar.b = str;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                nof nofVar = (nof) ((nof) this.c).d;
                while (nofVar != null) {
                    Object obj = nofVar.c;
                    sb.append(str);
                    String str2 = (String) nofVar.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    nofVar = (nof) nofVar.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                nof nofVar2 = (nof) ((nof) this.c).d;
                while (nofVar2 != null) {
                    Object obj2 = nofVar2.c;
                    sb2.append(str);
                    String str3 = (String) nofVar2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    nofVar2 = (nof) nofVar2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                nof nofVar3 = (nof) ((nof) this.c).d;
                while (nofVar3 != null) {
                    Object obj3 = nofVar3.c;
                    sb3.append(str);
                    String str4 = (String) nofVar3.b;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj3 == null || !obj3.getClass().isArray()) {
                        sb3.append(obj3);
                    } else {
                        sb3.append((CharSequence) Arrays.deepToString(new Object[]{obj3}), 1, r5.length() - 1);
                    }
                    nofVar3 = (nof) nofVar3.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public nof() {
        this.a = (byte) 4;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public nof(fr9 fr9Var) {
        this.a = (byte) 0;
        this.d = fr9Var;
        this.c = new AtomicLong((pg1.b.nextLong() & 65535) * 10000);
    }

    public /* synthetic */ nof(byte b) {
        this.a = b;
    }
}
