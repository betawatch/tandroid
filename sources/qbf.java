// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class qbf {
    public static final void a(StringBuilder sb, Iterator it, tnd tndVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(tnd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(tnd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(tnd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(tnd.a(entry2.getValue()));
            }
        }
    }
}
