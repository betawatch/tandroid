// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class tff {
    public static final void a(StringBuilder sb, Iterator it, rrd rrdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(rrd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(rrd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(rrd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(rrd.a(entry2.getValue()));
            }
        }
    }
}
