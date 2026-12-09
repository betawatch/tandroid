// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ief {
    public static final void a(StringBuilder sb, Iterator it, gqd gqdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(gqd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(gqd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(gqd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(gqd.a(entry2.getValue()));
            }
        }
    }
}
