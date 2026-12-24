// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ojf {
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
