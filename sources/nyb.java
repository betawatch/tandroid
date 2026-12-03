// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nyb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public nyb(String str) {
        this.b = str;
    }

    public static void a(myb mybVar) {
        if (mybVar != null) {
            if (mybVar.b < 0) {
                nyb nybVar = mybVar.e;
                int i = nybVar.a;
                nybVar.a = i - 1;
                mybVar.d = i;
            }
            mybVar.b = System.currentTimeMillis();
        }
    }

    public static void b(nyb nybVar) {
        if (nybVar != null) {
            ArrayList arrayList = nybVar.d;
            long currentTimeMillis = System.currentTimeMillis() - nybVar.c;
            StringBuilder sb = new StringBuilder(nybVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((myb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ue4.b(sb.toString());
        }
    }

    public static void c(nyb nybVar, String str) {
        if (nybVar != null) {
            nybVar.d.add(new lyb(nybVar, str));
        }
    }

    public static myb d(nyb nybVar, String str) {
        if (nybVar == null) {
            return null;
        }
        myb mybVar = new myb(nybVar, str);
        nybVar.d.add(mybVar);
        return mybVar;
    }
}
