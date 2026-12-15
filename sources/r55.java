// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r55 {
    public static volatile r55 b;
    public final HashSet a;

    public r55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public final void a(ii9 ii9Var) {
        for (int i = 0; i < ii9Var.d; i++) {
            this.a.add(new mia(((Integer) ii9Var.get(i)).intValue()));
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
