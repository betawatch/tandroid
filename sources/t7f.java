// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class t7f {
    public static final void a(StringBuilder sb, Iterator it, jkd jkdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(jkd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(jkd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(jkd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(jkd.a(entry2.getValue()));
            }
        }
    }
}
