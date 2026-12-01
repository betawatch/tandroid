// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class paf {
    public static final void a(StringBuilder sb, Iterator it, smd smdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(smd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(smd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(smd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(smd.a(entry2.getValue()));
            }
        }
    }
}
