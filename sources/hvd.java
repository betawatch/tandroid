// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hvd {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public hvd(String str) {
        this.b = str;
    }

    public static void a(gvd gvdVar) {
        if (gvdVar != null) {
            if (gvdVar.b < 0) {
                hvd hvdVar = gvdVar.e;
                int i = hvdVar.a;
                hvdVar.a = i - 1;
                gvdVar.d = i;
            }
            gvdVar.b = System.currentTimeMillis();
        }
    }

    public static void b(hvd hvdVar) {
        if (hvdVar != null) {
            ArrayList arrayList = hvdVar.d;
            long currentTimeMillis = System.currentTimeMillis() - hvdVar.c;
            StringBuilder sb = new StringBuilder(hvdVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((gvd) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            lk4.b(sb.toString());
        }
    }

    public static void c(hvd hvdVar, String str) {
        if (hvdVar != null) {
            hvdVar.d.add(new fvd(hvdVar, str));
        }
    }

    public static gvd d(hvd hvdVar, String str) {
        if (hvdVar == null) {
            return null;
        }
        gvd gvdVar = new gvd(hvdVar, str);
        hvdVar.d.add(gvdVar);
        return gvdVar;
    }
}
