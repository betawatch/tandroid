// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eo4 {
    public final ArrayList a;

    public eo4(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public final void a(StringBuilder sb) {
        sb.append(((Boolean) ho4.l(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void b(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            a(sb);
        }
    }
}
