// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class hgf {
    public static final void a(StringBuilder sb, Iterator it, fsd fsdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(fsd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(fsd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(fsd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(fsd.a(entry2.getValue()));
            }
        }
    }
}
