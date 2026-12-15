// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u55 {
    public static volatile u55 b;
    public final HashSet a;

    public u55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public final void a(li9 li9Var) {
        for (int i = 0; i < li9Var.d; i++) {
            this.a.add(new pia(((Integer) li9Var.get(i)).intValue()));
        }
    }

    public final Set b() {
        Set unmodifiableSet;
        synchronized (this.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(this.a);
        }
        return unmodifiableSet;
    }
}
