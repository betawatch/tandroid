// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class odf {
    public static final void a(StringBuilder sb, Iterator it, npd npdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(npd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(npd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(npd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(npd.a(entry2.getValue()));
            }
        }
    }
}
