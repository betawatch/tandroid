// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class idf {
    public static final void a(StringBuilder sb, Iterator it, ipd ipdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ipd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(ipd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ipd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(ipd.a(entry2.getValue()));
            }
        }
    }
}
