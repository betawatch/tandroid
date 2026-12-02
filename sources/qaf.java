// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
