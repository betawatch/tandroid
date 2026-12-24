// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class mtf {
    public static final void a(StringBuilder sb, Iterator it, kwd kwdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(kwd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(kwd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(kwd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(kwd.a(entry2.getValue()));
            }
        }
    }
}
