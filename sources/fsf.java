// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fsf {
    public static final void a(StringBuilder sb, Iterator it, bvd bvdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(bvd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(bvd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(bvd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(bvd.a(entry2.getValue()));
            }
        }
    }
}
