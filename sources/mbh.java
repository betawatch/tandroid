// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class mbh {
    public static final void a(StringBuilder sb, Iterator it, bef befVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(bef.a(entry.getKey()));
            sb.append(" : ");
            sb.append(bef.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(bef.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(bef.a(entry2.getValue()));
            }
        }
    }
}
