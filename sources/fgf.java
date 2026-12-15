// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class fgf {
    public static final void a(StringBuilder sb, Iterator it, dsd dsdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(dsd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(dsd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(dsd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(dsd.a(entry2.getValue()));
            }
        }
    }
}
