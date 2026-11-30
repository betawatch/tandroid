// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class h7f {
    public static final void a(StringBuilder sb, Iterator it, xjd xjdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xjd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(xjd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xjd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(xjd.a(entry2.getValue()));
            }
        }
    }
}
