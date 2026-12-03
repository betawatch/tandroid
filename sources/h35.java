// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class h35 {
    public static volatile h35 b;
    public final HashSet a;

    public h35(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public final void a(te9 te9Var) {
        for (int i = 0; i < te9Var.d; i++) {
            this.a.add(new uea(((Integer) te9Var.get(i)).intValue()));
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
