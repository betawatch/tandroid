// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nl4 {
    public final ArrayList a;

    public nl4(byte b) {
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
        sb.append(((Boolean) te4.l(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void b(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            a(sb);
        }
    }
}
