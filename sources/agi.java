// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class agi {
    public static final void a(StringBuilder sb, Iterator it, yof yofVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(yof.a(entry.getKey()));
            sb.append(" : ");
            sb.append(yof.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(yof.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(yof.a(entry2.getValue()));
            }
        }
    }
}
