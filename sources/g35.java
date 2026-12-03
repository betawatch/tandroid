// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class g35 {
    public static volatile g35 b;
    public final HashSet a;

    public g35(byte b2) {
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
