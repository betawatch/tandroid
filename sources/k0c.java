// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k0c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public k0c(String str) {
        this.b = str;
    }

    public static void a(j0c j0cVar) {
        if (j0cVar != null) {
            if (j0cVar.b < 0) {
                k0c k0cVar = j0cVar.e;
                int i = k0cVar.a;
                k0cVar.a = i - 1;
                j0cVar.d = i;
            }
            j0cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(k0c k0cVar) {
        if (k0cVar != null) {
            ArrayList arrayList = k0cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - k0cVar.c;
            StringBuilder sb = new StringBuilder(k0cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((j0c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            if4.b(sb.toString());
        }
    }

    public static void c(k0c k0cVar, String str) {
        if (k0cVar != null) {
            k0cVar.d.add(new i0c(k0cVar, str));
        }
    }

    public static j0c d(k0c k0cVar, String str) {
        if (k0cVar == null) {
            return null;
        }
        j0c j0cVar = new j0c(k0cVar, str);
        k0cVar.d.add(j0cVar);
        return j0cVar;
    }
}
