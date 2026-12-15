// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class dgf {
    public static final void a(StringBuilder sb, Iterator it, bsd bsdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(bsd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(bsd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(bsd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(bsd.a(entry2.getValue()));
            }
        }
    }
}
