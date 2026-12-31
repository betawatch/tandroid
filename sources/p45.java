// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p45 {
    public static volatile p45 b;
    public final HashSet a;

    public p45(byte b2) {
        switch (b2) {
            case 1:
                this.a = new HashSet();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public final void a(wd9 wd9Var) {
        for (int i = 0; i < wd9Var.d; i++) {
            this.a.add(new zca(((Integer) wd9Var.get(i)).intValue()));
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
