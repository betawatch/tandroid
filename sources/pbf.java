// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
