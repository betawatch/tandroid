// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s5c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public s5c(String str) {
        this.b = str;
    }

    public static void a(r5c r5cVar) {
        if (r5cVar != null) {
            if (r5cVar.b < 0) {
                s5c s5cVar = r5cVar.e;
                int i = s5cVar.a;
                s5cVar.a = i - 1;
                r5cVar.d = i;
            }
            r5cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(s5c s5cVar) {
        if (s5cVar != null) {
            ArrayList arrayList = s5cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - s5cVar.c;
            StringBuilder sb = new StringBuilder(s5cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((r5c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            zf4.b(sb.toString());
        }
    }

    public static void c(s5c s5cVar, String str) {
        if (s5cVar != null) {
            s5cVar.d.add(new q5c(s5cVar, str));
        }
    }

    public static r5c d(s5c s5cVar, String str) {
        if (s5cVar == null) {
            return null;
        }
        r5c r5cVar = new r5c(s5cVar, str);
        s5cVar.d.add(r5cVar);
        return r5cVar;
    }
}
