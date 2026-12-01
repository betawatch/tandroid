// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class qaf {
    public static final void a(StringBuilder sb, Iterator it, tmd tmdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(tmd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(tmd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(tmd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(tmd.a(entry2.getValue()));
            }
        }
    }
}
