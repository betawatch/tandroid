// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class k7i {
    public static final void a(StringBuilder sb, Iterator it, vgf vgfVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(vgf.a(entry.getKey()));
            sb.append(" : ");
            sb.append(vgf.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(vgf.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(vgf.a(entry2.getValue()));
            }
        }
    }
}
