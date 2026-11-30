// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class b9f {
    public static final void a(StringBuilder sb, Iterator it, pld pldVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(pld.a(entry.getKey()));
            sb.append(" : ");
            sb.append(pld.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(pld.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(pld.a(entry2.getValue()));
            }
        }
    }
}
