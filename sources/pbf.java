// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class pbf {
    public static final void a(StringBuilder sb, Iterator it, snd sndVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(snd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(snd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(snd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(snd.a(entry2.getValue()));
            }
        }
    }
}
