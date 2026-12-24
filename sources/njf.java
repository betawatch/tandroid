// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class njf {
    public static final void a(StringBuilder sb, Iterator it, nvd nvdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(nvd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(nvd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(nvd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(nvd.a(entry2.getValue()));
            }
        }
    }
}
