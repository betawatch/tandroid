// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class s3i {
    public static final void a(StringBuilder sb, Iterator it, zcf zcfVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(zcf.a(entry.getKey()));
            sb.append(" : ");
            sb.append(zcf.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(zcf.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(zcf.a(entry2.getValue()));
            }
        }
    }
}
