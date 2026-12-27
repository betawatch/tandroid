// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uwd {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public uwd(String str) {
        this.b = str;
    }

    public static void a(twd twdVar) {
        if (twdVar != null) {
            if (twdVar.b < 0) {
                uwd uwdVar = twdVar.e;
                int i = uwdVar.a;
                uwdVar.a = i - 1;
                twdVar.d = i;
            }
            twdVar.b = System.currentTimeMillis();
        }
    }

    public static void b(uwd uwdVar) {
        if (uwdVar != null) {
            ArrayList arrayList = uwdVar.d;
            long currentTimeMillis = System.currentTimeMillis() - uwdVar.c;
            StringBuilder sb = new StringBuilder(uwdVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((twd) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            mk4.b(sb.toString());
        }
    }

    public static void c(uwd uwdVar, String str) {
        if (uwdVar != null) {
            uwdVar.d.add(new swd(uwdVar, str));
        }
    }

    public static twd d(uwd uwdVar, String str) {
        if (uwdVar == null) {
            return null;
        }
        twd twdVar = new twd(uwdVar, str);
        uwdVar.d.add(twdVar);
        return twdVar;
    }
}
