// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
